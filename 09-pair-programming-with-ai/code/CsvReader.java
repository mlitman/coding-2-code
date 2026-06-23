/*
 * CsvReader.java — the GOOD AI output from Chapter 9, §9.4 (The Hallucinated API).
 *
 * Reads all lines of a file and splits each on commas using only real Java 17
 * APIs (String.split, not the hallucinated String.splitCsv()). Contrast with
 * the BAD output shown in the chapter, which calls a method that doesn't exist
 * and therefore won't compile.
 */

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvReader {
    public static List<String[]> readCsv(Path path) throws java.io.IOException {
        return Files.readAllLines(path)
            .stream()
            .map(line -> line.split(","))   // String.split(String) is real
            .toList();
    }

    // Demo: write a tiny CSV to a temp file, read it back, print row counts.
    public static void main(String[] args) throws java.io.IOException {
        Path tmp = Files.createTempFile("csvreader-demo", ".csv");
        Files.writeString(tmp, "name,role\nada,senior\ngrace,junior\n");
        List<String[]> rows = readCsv(tmp);
        System.out.println("rows read = " + rows.size());
        for (String[] row : rows) {
            System.out.println(String.join(" | ", row));
        }
        Files.deleteIfExists(tmp);
    }
}
