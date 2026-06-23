// CatechismPipeline.java
// Chapter 6, Section 6.8 — the smallest realistic end-to-end pipeline:
// read a CSV, validate each row (record compact constructor), write JSON
// via the atomic-write pattern. Depends on SimpleCsv, JsonOut, and SafeWrite.
// This is the seed shape for Project 6 (the full project decomposes further).

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CatechismPipeline {

    public record Entry(int number, String question, String answer) {
        public Entry {
            if (number < 1)              throw new IllegalArgumentException("number");
            if (question == null
                || !question.endsWith("?")) throw new IllegalArgumentException("question");
            if (answer == null
                || answer.isBlank())     throw new IllegalArgumentException("answer");
        }
    }

    public static List<Entry> readCsv(Path csv) throws Exception {
        List<String> lines = Files.readAllLines(csv);
        List<Entry> out = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {   // skip header row
            List<String> fields = SimpleCsv.parseLine(lines.get(i));
            if (fields.size() != 3) {
                throw new IllegalStateException(
                    "Line " + (i + 1) + ": expected 3 fields, got " + fields.size());
            }
            int n = Integer.parseInt(fields.get(0).trim());
            out.add(new Entry(n, fields.get(1).trim(), fields.get(2).trim()));
        }
        return out;
    }

    public static void writeJson(Path out, List<Entry> entries) throws Exception {
        List<JsonOut.Entry> j = new ArrayList<>();
        for (Entry e : entries) {
            j.add(new JsonOut.Entry(e.number(), e.question(), e.answer()));
        }
        String contents = JsonOut.writeAll(j);
        SafeWrite.writeAtomic(out, contents);
    }

    public static void main(String[] args) throws Exception {
        List<Entry> entries = readCsv(Path.of("catechism.csv"));
        System.out.println("Loaded " + entries.size() + " entries.");
        writeJson(Path.of("catechism.json"), entries);
        System.out.println("Wrote " + entries.size() + " entries to catechism.json.");
    }
}
