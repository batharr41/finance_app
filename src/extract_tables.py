import camelot
import sys
import os

# Function to run the extraction logic
def extract_and_export_tables(pdf_path):
    # Check if the file exists
    if not os.path.exists(pdf_path):
        print(f"Error: File not found at path: {pdf_path}", file=sys.stderr)
        return

    print(f"\n--- PROCESSING FILE: {pdf_path} ---")

    try:
        # Extract tables from the PDF
        tables = camelot.read_pdf(pdf_path, pages="all")

        # Number of tables found
        print("Total tables found:", tables.n)

        # Access and export
        for i, table in enumerate(tables):
            output_filename = f"table_{i}.csv"

            # Export the table as a CSV file
            table.to_csv(output_filename)

            # Print confirmation to command line
            print(f"Table {i} extracted and saved to: {output_filename}")

    except Exception as e:
        print(f"An error occurred during extraction for {pdf_path}: {e}", file=sys.stderr)


if __name__ == "__main__":
    # Check for command line arguments
    if len(sys.argv) < 2:
        print("Usage: python extract_tables.py <path/to/your/file.pdf>")
        sys.exit(1)

    # sys.argv[0] is the script name; sys.argv[1] is the first argument (the file path)
    pdf_file_path = sys.argv[1]

    extract_and_export_tables(pdf_file_path)