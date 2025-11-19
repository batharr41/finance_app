package com.example.fintracker;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

class Csv {
    public List<String> header;
    public List<List<String>> rows;
    public String name;

    public Csv() {
        header = new ArrayList<>();
        rows = new ArrayList<>();
        name = "";
    }

    @Override
    public String toString() {
        var builder = new StringBuilder();
        if (!name.isEmpty()) {
            builder.append("Name: %s \n".formatted(name));
        }
        builder.append("Rows: %4d \n".formatted(rows.size()));
        builder.append("Headers: %s".formatted(header.toString()));
        for (var i = 0; i < Math.min(rows.size(), 15); i++) {
            builder.append("\n%3d: %s".formatted(i + 1, rows.get(i).toString()));
        }
        return builder.toString();
    }
}

public class ReadCSV {
    public List<List<String>> rows;

    public ReadCSV() {
        rows = new ArrayList<>();
    }

    public Map<String, Csv> readMixed(File file, List<String> headers) {
        rows.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.printf("--- Reading File %s ---\n", file.getName());

            List<String> toks = new ArrayList<>();
            var isQuote = false;
            var tok = "";
            while ((line = reader.readLine()) != null) {
                for (var code : line.chars().toArray()) {
                    var c = (char) code;
                    if (c == '"') {
                        isQuote = !isQuote;
                        continue;
                    }
                    if (c == ',') {
                        if (!isQuote) {
                            toks.add(tok);
                            tok = "";
                            continue;
                        } else {
//                            c = '_';
                        }
                    }

                    tok += c;
                }
                if (!isQuote) {
                    rows.add(toks);
//                    System.out.println(" " + toks);
                    toks = new ArrayList<>();
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        return detectTables(headers);
    }

    public Map<String, Csv> detectTables(List<String> headers) {
        Map<String, Csv> tables = new HashMap<>();
        var exactMatches = new ArrayList<>();
        var curName = "Table1";
        for (var row : rows) {
            if (row.isEmpty()) continue;
            var isHeader = false;
            for (var head : headers) {
                if (row.getFirst().toLowerCase().startsWith(head.toLowerCase())) {
                    isHeader = true;
                    break;
                }
            }
            if (isHeader) {
                curName = "%s-%d".formatted(row.getFirst(), row.size());
//                System.out.println("Found header" + row);
                exactMatches.add(curName);
            }
            var skip = false;
            if (!tables.containsKey(curName)) {
                var csv = new Csv();
                csv.header = row;
                csv.name = curName;
                tables.put(curName, csv);
                skip = true;
            }
            if (skip) {
                continue;
            }
            var csv = tables.getOrDefault(curName, new Csv());
            csv.rows.add(row);
        }
        for (var key : tables.keySet()) {
            var table = tables.get(key);
            if (!exactMatches.contains(key)) {
                tables.remove(key);
            }
            System.out.println(table);
        }
        return tables;
    }

    public static void main(String[] args) {
        ReadCSV merger = new ReadCSV();
        List<String> validHeaderIndicators = List.of("TRANSACTION TYPE", "Receipt No", "Description", "Ref");
//        List<String> validHeaderIndicators = List.of("Ref");
        File mixedCsv = new File("./libs/mixed.csv");
        var tables = merger.readMixed(mixedCsv, validHeaderIndicators);
    }
}
