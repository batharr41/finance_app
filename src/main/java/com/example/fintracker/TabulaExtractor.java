package com.example.fintracker;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class TabulaExtractor {

    // IMPORTANT: Update this path to the location of your built JAR file
    private static final String TABULA_JAR_PATH = "./libs/tabula-1.0.5-jar-with-dependencies.jar";

    /**
     * Executes the Tabula JAR as a subprocess for a list of PDF files.
     * Each extracted table is saved as a separate CSV file in the same directory 
     * as the input PDF.
     * * @param pdfFiles A list of PDF files to process.
     * @return A list of absolute paths to the newly created CSV files.
     */
    public List<String> extractTables(List<File> pdfFiles) {
        List<String> extractedCsvPaths = new ArrayList<>();

        if (pdfFiles == null || pdfFiles.isEmpty()) {
            System.out.println("No PDF files provided for extraction.");
            return extractedCsvPaths;
        }

        File tabulaJar = new File(TABULA_JAR_PATH);
        if (!tabulaJar.exists()) {
            System.err.println("FATAL ERROR: Tabula JAR not found at: " + TABULA_JAR_PATH);
            return extractedCsvPaths;
        }

        // Iterate through all provided PDFs
        for (File pdfFile : pdfFiles) {
            System.out.println("\n--- Processing File: " + pdfFile.getName() + " ---");

            // Define the output file path in the same directory as the PDF
            String outputFilePath = pdfFile.getParent() + File.separator + pdfFile.getName().replace(".pdf", "") + "_extracted.csv";

            // Build the command: java -jar <JAR> -o <OUTFILE> -l -p all <PDF_FILE>
            List<String> command = new ArrayList<>();
            command.add("java");
            command.add("-jar");
            command.add(TABULA_JAR_PATH);

            // Output file path
            command.add("-o");
            command.add(outputFilePath);

            // Extraction modes: -l for lattice (ruled tables)
            command.add("-l");

            // Pages: -p all
            command.add("-p");
            command.add("all");

            // Input file
            command.add(pdfFile.getAbsolutePath());

            // --- Execute the Process ---
            try {
                ProcessBuilder pb = new ProcessBuilder(command);
                pb.redirectErrorStream(true); // Merge stderr into stdout
                Process p = pb.start();

                // Capture and print output/errors from the subprocess
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        // Print the output from the Tabula JAR
                        System.out.println("  [Tabula Output] " + line);
                    }
                }

                int exitCode = p.waitFor();

                if (exitCode == 0) {
                    System.out.println("--- SUCCESS: Extracted to: " + outputFilePath);
                    extractedCsvPaths.add(outputFilePath);
                } else {
                    System.err.println("--- FAILURE: Tabula process exited with code " + exitCode);
                }

            } catch (IOException | InterruptedException e) {
                System.err.println("Java Process Error for file " + pdfFile.getName() + ": " + e.getMessage());
            }
        }
        return extractedCsvPaths;
    }

    public static void main(String[] args) {
        TabulaExtractor extractor = new TabulaExtractor();

        // --- Mocking Input Files for Demonstration ---
        List<File> filesToProcess = new ArrayList<>();
        // Create dummy file objects (MUST point to actual PDF files for real use)
        filesToProcess.add(new File("./libs/2024.pdf"));
        filesToProcess.add(new File("./libs/2025.pdf"));

        // --- Run Extraction ---
        List<String> results = extractor.extractTables(filesToProcess);

        System.out.println("\n==================================");
        System.out.println("Extraction Complete. Total CSVs created: " + results.size());
        results.forEach(path -> System.out.println("- " + path));
    }
}