/*
 * Sabotaged2Test.java — test suite for Sabotaged2.java (Project 5, Medium tier).
 *
 * The suite that WOULD pass on the un-sabotaged ScoreBook. Against the provided
 * Sabotaged2.java, the three subtle bugs make a few of these fail — but only the
 * edge-case tests. The happy-path tests still pass, which is exactly why these
 * bugs are "subtle." Audit this suite (Project M2): it has gaps; add tests that
 * close them. Add your regression tests here too.
 *
 * Hand-rolled assertions (no external jar):
 *   javac Sabotaged2Test.java Sabotaged2.java && java Sabotaged2Test
 * Running this harness does NOT count against your 5-run budget.
 */

public class Sabotaged2Test {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        emptyBookCounts();
        recordIncreasesCount();
        recordRejectsOutOfRange();
        highestOfSeveral();
        lowestOfSeveral();              // edge: reveals the lowest() init bug
        passingCountCountsAtSixty();    // edge: reveals the >= boundary bug
        averageRoundsDown();
        summaryHasNoTrailingSpace();    // reveals the trailing-space bug

        System.out.println();
        System.out.println("PASSED: " + passed + "   FAILED: " + failed);
        if (failed > 0) {
            System.out.println("Failures (mostly edge cases) point at the subtle bugs.");
        }
    }

    static void emptyBookCounts() {
        Sabotaged2 b = new Sabotaged2();
        assertEquals("emptyBookCounts", 0, b.count());
        assertEquals("emptyBook highest is 0", 0, b.highest());
        assertEquals("emptyBook average is 0", 0, b.average());
    }

    static void recordIncreasesCount() {
        Sabotaged2 b = new Sabotaged2();
        b.record(50);
        b.record(70);
        assertEquals("recordIncreasesCount", 2, b.count());
    }

    static void recordRejectsOutOfRange() {
        Sabotaged2 b = new Sabotaged2();
        assertThrows("record rejects 101", IllegalArgumentException.class, () -> b.record(101));
        assertThrows("record rejects -1", IllegalArgumentException.class, () -> b.record(-1));
    }

    static void highestOfSeveral() {
        Sabotaged2 b = new Sabotaged2();
        b.record(40);
        b.record(90);
        b.record(70);
        assertEquals("highestOfSeveral", 90, b.highest());
    }

    static void lowestOfSeveral() {
        Sabotaged2 b = new Sabotaged2();
        b.record(40);
        b.record(90);
        b.record(70);
        // Minimum is 40. A buggy lowest() that never drops below its sentinel
        // will report 0 here.
        assertEquals("lowestOfSeveral", 40, b.lowest());
    }

    static void passingCountCountsAtSixty() {
        Sabotaged2 b = new Sabotaged2();
        b.record(60);   // exactly the boundary — "60 or above" passes
        b.record(59);   // just below — fails
        b.record(80);
        assertEquals("passingCountCountsAtSixty", 2, b.passingCount());
    }

    static void averageRoundsDown() {
        Sabotaged2 b = new Sabotaged2();
        b.record(90);
        b.record(60);
        b.record(40);   // sum 190 / 3 = 63 (rounded down)
        assertEquals("averageRoundsDown", 63, b.average());
    }

    static void summaryHasNoTrailingSpace() {
        Sabotaged2 b = new Sabotaged2();
        b.record(90);
        b.record(60);
        b.record(40);
        String s = b.summary();
        assertFalse("summary has no trailing space", s.endsWith(" "));
        assertFalse("summary has no leading space", s.startsWith(" "));
    }

    // --- tiny assertion helpers --------------------------------------------

    static void assertEquals(String label, Object expected, Object actual) {
        if (expected == null ? actual == null : expected.equals(actual)) {
            pass(label);
        } else {
            fail(label, "expected <" + expected + "> but was <" + actual + ">");
        }
    }

    static void assertFalse(String label, boolean cond) {
        if (!cond) pass(label); else fail(label, "expected false");
    }

    static void assertThrows(String label, Class<? extends Throwable> expected, Runnable body) {
        try {
            body.run();
            fail(label, "expected " + expected.getSimpleName() + " but nothing was thrown");
        } catch (Throwable t) {
            if (expected.isInstance(t)) {
                pass(label);
            } else {
                fail(label, "expected " + expected.getSimpleName()
                        + " but got " + t.getClass().getSimpleName());
            }
        }
    }

    static void pass(String label) {
        passed++;
        System.out.println("PASS  " + label);
    }

    static void fail(String label, String why) {
        failed++;
        System.out.println("FAIL  " + label + " — " + why);
    }
}
