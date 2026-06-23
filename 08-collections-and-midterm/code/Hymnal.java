/*
 * Tier targeted:   Normal + Medium (M1 tests live in HymnalTest.java; M2 remove
 *                  is implemented below).
 * Features done:   record + validation, CSV load with careful parsing, the
 *                  master List + author/meter indices, findByAuthor /
 *                  findByMeter / uniqueAuthors / add / remove / saveCsv (atomic),
 *                  malformed-line reporting, a main demo.
 * What I learned:  Building the indices inside the load loop keeps everything
 *                  consistent; the atomic write is just write-temp-then-rename.
 * What I'd change: Could split the parser out further, but SimpleCsv is enough.
 * AI usage:        NONE — this is the sample solution to a practice midterm.
 *
 * Hymnal.java — SAMPLE SOLUTION to the Chapter 8 practice midterm prompt in
 * sample_midterm.txt ("Hymnal Catalog"). Read this AFTER your own 60-minute
 * timed run and compare. There are many correct solutions; this is one.
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeSet;

public class Hymnal {

    private final List<Hymn> hymns = new ArrayList<>();
    private final Map<String, List<Hymn>> byAuthor = new HashMap<>();
    private final Map<String, List<Hymn>> byMeter = new HashMap<>();

    /** Build an empty hymnal (useful for tests and programmatic construction). */
    public Hymnal() { }

    /** Build a hymnal by loading and parsing the CSV at {@code csv}. */
    public Hymnal(Path csv) throws IOException {
        loadCsv(csv);
    }

    private void loadCsv(Path csv) throws IOException {
        List<String> lines = Files.readAllLines(csv);
        for (int i = 0; i < lines.size(); i++) {
            if (i == 0) {
                continue;   // header row
            }
            String raw = lines.get(i);
            if (raw.isBlank()) {
                continue;   // tolerate blank lines silently
            }
            int lineNumber = i + 1;   // 1-based, counting the header
            try {
                List<String> f = SimpleCsv.parseLine(raw);
                if (f.size() != 4) {
                    throw new IllegalArgumentException(
                            "expected 4 fields, got " + f.size());
                }
                String title = f.get(0).trim();
                String author = f.get(1).trim();
                String yearStr = f.get(2).trim();
                String meter = f.get(3).trim();
                int year;
                try {
                    year = Integer.parseInt(yearStr);
                } catch (NumberFormatException nfe) {
                    throw new IllegalArgumentException(
                            "non-numeric year: '" + yearStr + "'");
                }
                Hymn h = new Hymn(title, author, year, meter);   // validates
                add(h);
            } catch (IllegalArgumentException ex) {
                System.err.println("Skipping line " + lineNumber + ": "
                        + ex.getMessage());
            }
        }
    }

    /** Add a hymn to the master list and to both indices. */
    public void add(Hymn h) {
        hymns.add(h);
        byAuthor.computeIfAbsent(h.author(), k -> new ArrayList<>()).add(h);
        byMeter.computeIfAbsent(h.meter(), k -> new ArrayList<>()).add(h);
    }

    /**
     * Remove a hymn from the master list and both indices.
     * @return true if it was present and removed, false otherwise.
     */
    public boolean remove(Hymn h) {
        boolean removed = hymns.remove(h);
        if (removed) {
            removeFromIndex(byAuthor, h.author(), h);
            removeFromIndex(byMeter, h.meter(), h);
        }
        return removed;
    }

    private static void removeFromIndex(Map<String, List<Hymn>> index,
                                        String key, Hymn h) {
        List<Hymn> bucket = index.get(key);
        if (bucket != null) {
            bucket.remove(h);
            if (bucket.isEmpty()) {
                index.remove(key);
            }
        }
    }

    /** All hymns by the given author (empty list if none). */
    public List<Hymn> findByAuthor(String author) {
        return new ArrayList<>(byAuthor.getOrDefault(author, List.of()));
    }

    /** All hymns of the given meter-class (empty list if none). */
    public List<Hymn> findByMeter(String meter) {
        return new ArrayList<>(byMeter.getOrDefault(meter, List.of()));
    }

    /** Every distinct author, sorted alphabetically. */
    public Set<String> uniqueAuthors() {
        return new TreeSet<>(byAuthor.keySet());
    }

    public int size() {
        return hymns.size();
    }

    /**
     * Write the whole hymnal back to {@code csv} atomically: write to a temp
     * file in the same directory, then rename over the target. The previous
     * good copy is never half-overwritten.
     */
    public void saveCsv(Path csv) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("title,author,year,meter\n");
        for (Hymn h : hymns) {
            sb.append(SimpleCsv.joinLine(
                    h.title(), h.author(), Integer.toString(h.year()), h.meter()));
            sb.append('\n');
        }
        Path dir = csv.toAbsolutePath().getParent();
        Path temp = Files.createTempFile(dir, "hymnal", ".csv.tmp");
        Files.writeString(temp, sb.toString());
        Files.move(temp, csv,
                StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.ATOMIC_MOVE);
    }

    public static void main(String[] args) throws IOException {
        Path csv = Path.of("data/hymns.csv");
        Hymnal hymnal = new Hymnal(csv);
        System.out.println("Loaded " + hymnal.size() + " hymns.\n");

        System.out.println("Common-meter hymns:");
        for (Hymn h : hymnal.findByMeter("Common")) {
            System.out.println("  " + h.title() + " — " + h.author()
                    + " (" + h.year() + ")");
        }

        System.out.println("\nUnique authors (sorted):");
        for (String a : hymnal.uniqueAuthors()) {
            System.out.println("  " + a);
        }

        Hymn added = new Hymn("It Is Well with My Soul",
                "Horatio Spafford", 1873, "Common");
        hymnal.add(added);
        System.out.println("\nAdded: " + added.title() + " — "
                + added.author() + " (" + added.year() + ") [" + added.meter() + "]");

        hymnal.saveCsv(csv);
        System.out.println("Saved " + hymnal.size() + " hymns.");
    }
}
