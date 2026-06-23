/*
 * HymnalSelfCheck.java — a plain-Java (no-JUnit) check harness for the sample
 * Hymnal solution, so it runs anywhere with only the standard library. On the
 * real midterm you'd write these as JUnit @Test methods (Medium tier M1); the
 * assertions are identical in spirit. Run main; every check should print PASS.
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

public class HymnalSelfCheck {

    private static int failures = 0;

    public static void main(String[] args) throws IOException {
        Path csv = writeGoodCsv();
        Hymnal hymnal = new Hymnal(csv);

        check("load count is 4", hymnal.size() == 4);

        List<Hymn> newton = hymnal.findByAuthor("John Newton");
        check("findByAuthor returns Newton's hymn", newton.size() == 1
                && newton.get(0).title().equals("Amazing Grace"));
        check("findByAuthor unknown is empty (not null)",
                hymnal.findByAuthor("Nobody").isEmpty());

        check("findByMeter Irregular returns 2",
                hymnal.findByMeter("Irregular").size() == 2);

        Set<String> authors = hymnal.uniqueAuthors();
        check("uniqueAuthors has 4 distinct", authors.size() == 4);
        check("uniqueAuthors is sorted, first is Dallan Forgaill",
                authors.iterator().next().equals("Dallan Forgaill"));

        int commonBefore = hymnal.findByMeter("Common").size();
        Hymn extra = new Hymn("It Is Well", "Horatio Spafford", 1873, "Common");
        hymnal.add(extra);
        check("add grows the master list", hymnal.size() == 5);
        check("add updates the author index",
                hymnal.findByAuthor("Horatio Spafford").size() == 1);
        check("add updates the meter index",
                hymnal.findByMeter("Common").size() == commonBefore + 1);

        check("remove present returns true and shrinks", removeWorks(hymnal, extra));
        check("remove absent returns false",
                !hymnal.remove(new Hymn("Ghost", "No One", 1, "Chant")));

        roundTrip(csv);

        malformedIsSkipped();

        Files.deleteIfExists(csv);

        if (failures == 0) {
            System.out.println("\nAll checks PASSED.");
        } else {
            System.out.println("\n" + failures + " check(s) FAILED.");
        }
    }

    private static boolean removeWorks(Hymnal hymnal, Hymn extra) {
        int before = hymnal.size();
        boolean removed = hymnal.remove(extra);
        return removed && hymnal.size() == before - 1
                && hymnal.findByAuthor("Horatio Spafford").isEmpty();
    }

    private static void roundTrip(Path csv) throws IOException {
        Hymnal h1 = new Hymnal(csv);
        Hymn added = new Hymn("Crown Him with Many Crowns",
                "Matthew Bridges", 1851, "Common");
        h1.add(added);
        Path out = Files.createTempFile("hymnal-roundtrip", ".csv");
        h1.saveCsv(out);
        Hymnal h2 = new Hymnal(out);
        check("round-trip preserves count", h2.size() == h1.size());
        check("round-trip preserves the added hymn",
                h2.findByAuthor("Matthew Bridges").size() == 1);
        Files.deleteIfExists(out);
    }

    private static void malformedIsSkipped() throws IOException {
        Path bad = Files.createTempFile("hymns-bad", ".csv");
        Files.writeString(bad,
                "title,author,year,meter\n"
              + "\"Good Hymn\",\"Real Author\",1700,Common\n"   // good
              + "\"No Year\",\"Author\",,Common\n"               // empty year
              + "\"Bad Year\",\"Author\",notanumber,Common\n"    // non-numeric
              + "\"Bad Meter\",\"Author\",1700,Polka\n"          // unknown meter
              + "\"Too\",\"Few\",1700\n");                       // 3 fields
        Hymnal h = new Hymnal(bad);
        check("malformed lines skipped; only the 1 good line survives",
                h.size() == 1);
        Files.deleteIfExists(bad);
    }

    private static Path writeGoodCsv() throws IOException {
        Path csv = Files.createTempFile("hymns-good", ".csv");
        Files.writeString(csv,
                "title,author,year,meter\n"
              + "\"Amazing Grace\",\"John Newton\",1779,Common\n"
              + "\"Be Thou My Vision\",\"Dallan Forgaill\",1905,Irregular\n"
              + "\"A Mighty Fortress Is Our God\",\"Martin Luther\",1529,Irregular\n"
              + "\"Of the Father's Love Begotten\",\"Prudentius\",405,Chant\n");
        return csv;
    }

    private static void check(String label, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + label);
        } else {
            System.out.println("FAIL: " + label);
            failures++;
        }
    }
}
