package com.example.fintracker;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.csv.QuoteMode;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a single table found within the CSV file.
 * The structure (hash code of the header list) is used for merging.
 */
class CsvTable {
    public List<String> header;
    public List<List<String>> rows;

    public CsvTable(List<String> header) {
        this.header = header;
        this.rows = new ArrayList<>();
    }

    // Used to identify tables with the same structure for merging
    @Override
    public int hashCode() {
        return header.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CsvTable other = (CsvTable) obj;
        return header.equals(other.header);
    }
}

public class SmartCsvMerger {

    /**
     * Reads a mixed CSV file, separates distinct tables, and merges tables
     * with identical headers (column structure).
     *
     * @param csvFile          The CSV file to process.
     * @param headerIndicators List of strings where if the first cell matches one, it's a header.
     * @param ignoreIndicators List of strings where if the first cell matches one, the table is ignored.
     * @return A list of merged CsvTable objects.
     */
    public Map<Integer, CsvTable> mergeTables(
            File csvFile,
            List<String> headerIndicators,
            List<String> ignoreIndicators) {

        // Use a Map to automatically group and merge tables by their header's hash code
        Map<Integer, CsvTable> mergedTables = new HashMap<>();
        CsvTable currentTable = null;

        // Convert ignore indicators to lowercase for efficient, case-insensitive check
        List<String> lowerCaseIgnoreIndicators = ignoreIndicators.stream()
                .map(s -> s.toLowerCase(Locale.ROOT))
                .collect(Collectors.toList());

        try (Reader reader = new FileReader(csvFile);
             // Use withIgnoreEmptyLines(true) to skip empty rows left between tables
             CSVParser parser = new CSVParser(reader, CSVFormat.DEFAULT
//                     .withIgnoreEmptyLines(true)
//                     .withQuoteMode(QuoteMode.NON_NUMERIC)
             )) {

            var no = 0;
            for (CSVRecord record : parser) {
//                if (record.size() == 0) continue;

                // Get the first cell for header/ignore checks
                String firstCell = record.get(0).trim();
                List<String> rowData = toList(record);

                // --- 1. CHECK FOR HEADER START (Start of a new Table) ---
                System.out.println(rowData);
                if (no > 20) break;
                no++;
            }

            // Merge the last table after the loop finishes
            if (currentTable != null) {
                mergeTable(mergedTables, currentTable);
            }

        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
        }

        return mergedTables;
    }

    /**
     * Utility to check if the first cell indicates a new table header.
     * Checks if the first cell contains any of the header indicator strings (case-insensitive).
     */
    private boolean isHeader(String firstCell, List<String> headerIndicators) {
        String lowerFirstCell = firstCell.toLowerCase(Locale.ROOT);
        return headerIndicators.stream()
                .anyMatch(indicator -> lowerFirstCell.contains(indicator.toLowerCase(Locale.ROOT)));
    }

    /**
     * Utility to check if the table should be ignored based on the first cell.
     * Checks if the first cell contains any of the ignore indicator strings (case-insensitive).
     */
    private boolean shouldIgnore(String firstCell, List<String> lowerCaseIgnoreIndicators) {
        String lowerFirstCell = firstCell.toLowerCase(Locale.ROOT);
        return lowerCaseIgnoreIndicators.stream()
                .anyMatch(lowerFirstCell::contains);
    }

    /**
     * Adds the current table to the map of merged tables, grouping by header structure.
     */
    private void mergeTable(Map<Integer, CsvTable> mergedTables, CsvTable newTable) {
        int key = newTable.hashCode();

        if (mergedTables.containsKey(key)) {
            // Found a table with the same structure, merge rows
            System.out.println("Merging rows into existing table structure.");
            mergedTables.get(key).rows.addAll(newTable.rows);
        } else {
            // New unique table structure
            System.out.println("Found new unique table structure.");
            mergedTables.put(key, newTable);
        }
    }

    /**
     * Converts a CSVRecord into a List<String>.
     */
    private List<String> toList(CSVRecord record) {
        List<String> list = new ArrayList<>();
        record.forEach(list::add);
        return list;
    }


    public static void main(String[] args) {
        SmartCsvMerger merger = new SmartCsvMerger();

        // --- 1. Define Indicators ---
        // Headers that define the start of a valid table. (e.g., 'Date' indicates a transaction table)
        List<String> validHeaderIndicators = List.of("TRANSACTION TYPE", "Receipt No", "Description", "Ref");

        // Headers that, if encountered, mark a table that should be skipped (e.g., summary sections).
        List<String> ignoreIndicators = List.of("Account Summary", "Balance Breakdown", "Page");

        // --- 2. Define File Path ---
        // NOTE: Replace this with the path to your merged CSV file.
        File mixedCsv = new File("./libs/mixed.csv");

        if (!mixedCsv.exists()) {
            System.out.println("Sample CSV file not found. Please update path to a valid file.");
            return;
        }

        // --- 3. Run Merge ---
        Map<Integer, CsvTable> resultsMap = merger.mergeTables(mixedCsv, validHeaderIndicators, ignoreIndicators);

        // --- 4. Print Summary ---
        System.out.println("\n--- Final Merged Summary ---");
        System.out.println("Total unique table structures found: " + resultsMap.size());

        int tableIndex = 1;
        for (CsvTable table : resultsMap.values()) {
            System.out.println("Table " + tableIndex + " (Rows: " + table.rows.size() + "):");
            System.out.println("  Header: " + table.header.stream().collect(Collectors.joining(" | ")));
            // Print a sample row
            if (!table.rows.isEmpty()) {
                System.out.println("  Sample Row: " + table.rows.get(0));
            }
            System.out.println(" " + table.rows);
            tableIndex++;
        }

    }
}