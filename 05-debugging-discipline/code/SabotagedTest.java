/*
 * SabotagedTest.java — test suite for Sabotaged.java (Project 5, Normal tier).
 *
 * This is the suite that WOULD pass on the un-sabotaged Roster. Against the
 * provided Sabotaged.java, some of these tests fail — those failures point you
 * at the planted bugs. Add your own regression tests here as you fix each bug.
 *
 * Written with hand-rolled assertions (no external jar) so it runs anywhere via
 *   javac SabotagedTest.java Sabotaged.java && java SabotagedTest
 * If your course has JUnit 5 configured (Appendix B/C), the same assertions map
 * one-to-one onto @Test methods with assertEquals / assertTrue / assertThrows.
 * NOTE: running this test harness does NOT count against your 5-run budget —
 * only running the main app (java Sabotaged) does.
 */

import java.util.List;

public class SabotagedTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        newRosterIsEmpty();
        addIncreasesSize();
        addThenContains();
        duplicateNameIsNotAddedTwice();
        getMembersReturnsAllInJoinOrder();
        removeDecreasesSize();
        removeMissingIsNoOp();
        addNullThrows();
        addEmptyThrows();

        System.out.println();
        System.out.println("PASSED: " + passed + "   FAILED: " + failed);
        if (failed > 0) {
            System.out.println("Some tests failed — those failures point at the planted bugs.");
        }
    }

    // --- intended-behavior tests -------------------------------------------

    static void newRosterIsEmpty() {
        Sabotaged r = new Sabotaged();
        assertEquals("newRosterIsEmpty", 0, r.size());
    }

    static void addIncreasesSize() {
        Sabotaged r = new Sabotaged();
        r.add("Ada");
        assertEquals("addIncreasesSize (one member)", 1, r.size());
        r.add("Grace");
        assertEquals("addIncreasesSize (two members)", 2, r.size());
    }

    static void addThenContains() {
        Sabotaged r = new Sabotaged();
        r.add("Ada");
        assertTrue("addThenContains finds the new member", r.contains("Ada"));
        assertFalse("addThenContains does not find a missing member", r.contains("Linus"));
    }

    static void duplicateNameIsNotAddedTwice() {
        Sabotaged r = new Sabotaged();
        r.add("Ada");
        r.add("Ada");
        assertEquals("duplicateNameIsNotAddedTwice", 1, r.size());
    }

    static void getMembersReturnsAllInJoinOrder() {
        Sabotaged r = new Sabotaged();
        r.add("Ada");
        r.add("Grace");
        r.add("Linus");
        List<String> names = r.getMembers();
        assertEquals("getMembers size", 3, names.size());
        if (names.size() == 3) {
            assertEquals("getMembers[0]", "Ada", names.get(0));
            assertEquals("getMembers[1]", "Grace", names.get(1));
            assertEquals("getMembers[2]", "Linus", names.get(2));
        }
    }

    static void removeDecreasesSize() {
        Sabotaged r = new Sabotaged();
        r.add("Ada");
        r.add("Grace");
        r.remove("Ada");
        assertEquals("removeDecreasesSize", 1, r.size());
        assertFalse("removed member is gone", r.contains("Ada"));
    }

    static void removeMissingIsNoOp() {
        Sabotaged r = new Sabotaged();
        r.add("Ada");
        r.remove("Nobody");
        assertEquals("removeMissingIsNoOp", 1, r.size());
    }

    static void addNullThrows() {
        Sabotaged r = new Sabotaged();
        assertThrows("addNullThrows", NullPointerException.class, () -> r.add(null));
    }

    static void addEmptyThrows() {
        Sabotaged r = new Sabotaged();
        assertThrows("addEmptyThrows", IllegalArgumentException.class, () -> r.add(""));
    }

    // --- tiny assertion helpers --------------------------------------------

    static void assertEquals(String label, Object expected, Object actual) {
        if (expected == null ? actual == null : expected.equals(actual)) {
            pass(label);
        } else {
            fail(label, "expected <" + expected + "> but was <" + actual + ">");
        }
    }

    static void assertTrue(String label, boolean cond) {
        if (cond) pass(label); else fail(label, "expected true");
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
