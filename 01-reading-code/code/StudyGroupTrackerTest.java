/*
 * StudyGroupTrackerTest.java
 * A small, dependency-free test suite that StudyGroupTracker passes TODAY.
 *
 * Provided AS-IS for Project 1's Hard tier: a refactor must keep every one of
 * these green, because the bar is "preserve behavior." Note that these tests
 * pin CURRENT behavior, including some of its quirks — they are not a
 * specification of correct behavior. Run with: java StudyGroupTrackerTest
 *
 * (Self-contained so it compiles with plain `javac` and needs no JUnit jar.)
 */

public class StudyGroupTrackerTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String label, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + label);
        }
    }

    private static void checkEquals(String label, Object expected, Object actual) {
        boolean ok = (expected == null) ? actual == null : expected.equals(actual);
        if (ok) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + label
                + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }

    public static void main(String[] args) {
        // --- StudyGroupTracker basics ---
        StudyGroupTracker tracker = new StudyGroupTracker(5);
        checkEquals("new tracker has zero groups", 0, tracker.groupCount());

        check("addGroup succeeds under capacity", tracker.addGroup("Romans"));
        checkEquals("groupCount is 1 after one add", 1, tracker.groupCount());

        // findGroup is called with the SAME interned literal it was added with,
        // so the (buggy) == comparison happens to succeed here.
        check("findGroup finds an added group by identical literal",
            tracker.findGroup("Romans") != null);

        // recordAttendance against an existing group returns true.
        check("recordAttendance to existing group returns true",
            tracker.recordAttendance("Romans", "Alice"));
        // recordAttendance against a missing group returns false.
        check("recordAttendance to missing group returns false",
            !tracker.recordAttendance("Ephesians", "Bob"));

        // --- StudyGroup behavior ---
        StudyGroup g = new StudyGroup("Galatians");
        checkEquals("new group has zero members", 0, g.memberCount());
        checkEquals("new group has zero sessions", 0, g.getSessions());

        g.markPresent("Alice");
        g.markPresent("Bob");
        g.markPresent("Alice");
        checkEquals("two distinct members registered", 2, g.memberCount());
        checkEquals("three markPresent calls count three sessions", 3, g.getSessions());
        checkEquals("Alice attended two sessions", 2, g.attendedBy("Alice"));
        checkEquals("Bob attended one session", 1, g.attendedBy("Bob"));
        checkEquals("unknown member attended zero", 0, g.attendedBy("Zed"));

        // attendanceRate pins CURRENT integer-division behavior: with 3 sessions,
        // attended/sessions truncates to 0 before the *100, so the rate is 0.
        checkEquals("attendanceRate truncates to 0 (current behavior)",
            0, g.attendanceRate("Alice"));

        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed != 0) {
            throw new AssertionError(failed + " test(s) failed");
        }
    }
}
