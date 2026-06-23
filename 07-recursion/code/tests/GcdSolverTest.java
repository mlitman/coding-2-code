/*
 * GcdSolverTest.java — STARTER JUnit 5 harness for Project 7, Problem 1.
 *
 * This is a starter, not a solution. It gives you the imports, the class, and
 * the first few "at minimum" cases from the spec already written so you can see
 * the pattern. Finish the TODOs (the rubric wants at least 5 passing tests per
 * problem). You write GcdSolver.java; this file tests it.
 *
 * Run it the way Appendix B (JUnit 5 + Maven Setup) describes.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GcdSolverTest {

    @Test
    void classicCases() {
        assertEquals(6, GcdSolver.gcd(48, 18));
        assertEquals(25, GcdSolver.gcd(100, 75));
        assertEquals(1, GcdSolver.gcd(17, 13)); // coprime
    }

    @Test
    void zeroCases() {
        assertEquals(5, GcdSolver.gcd(0, 5));
        assertEquals(5, GcdSolver.gcd(5, 0));
        assertEquals(0, GcdSolver.gcd(0, 0)); // defined as 0 by convention
    }

    @Test
    void negativeInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> GcdSolver.gcd(-1, 5));
        // TODO: also assert gcd(5, -1) throws.
    }

    // TODO: add at least two more tests of your own (e.g. equal inputs gcd(9, 9),
    // a larger pair, or that the exception message names the offending value).
}
