// VerseLoader.java — the I/O class for the Daily Verse Rotator sample-final reference.
// Reads a CSV of `reference,text` rows into Verse objects. Splits on the FIRST comma only
// so that verse text may itself contain commas. Exceptions are handled deliberately at the
// I/O boundary (the Chapter 3 / P3 skill). Reference solution for Chapter 16 §exercises.

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class VerseLoader {

    private VerseLoader() {}  // static utility

    /**
     * Loads verses from a CSV file of `reference,text` rows.
     * Blank lines and lines beginning with '#' are skipped.
     * Throws IOException if the file cannot be read — the caller decides what to do.
     */
    public static List<Verse> load(Path csv) throws IOException {
        List<String> lines = Files.readAllLines(csv);
        List<Verse> verses = new ArrayList<>();
        int lineNo = 0;
        for (String raw : lines) {
            lineNo++;
            String line = raw.strip();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            int comma = line.indexOf(',');
            if (comma < 0) {
                throw new IOException("Malformed CSV at line " + lineNo
                        + " (no comma): " + line);
            }
            String reference = line.substring(0, comma);
            String text = line.substring(comma + 1);
            verses.add(new Verse(reference, text));
        }
        if (verses.isEmpty()) {
            throw new IOException("No verses found in " + csv);
        }
        return verses;
    }

    /**
     * Convenience wrapper that converts the checked IOException into an unchecked one,
     * for the call sites (like tests) where failing to read is a programming error.
     */
    public static List<Verse> loadUnchecked(Path csv) {
        try {
            return load(csv);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not load verses from " + csv, e);
        }
    }
}
