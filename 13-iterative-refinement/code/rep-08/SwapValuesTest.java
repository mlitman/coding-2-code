/*
 * SwapValuesTest.java — Chapter 13, Rep 8. JUnit 5 test suite (3 tests).
 * Fails against the provided SwapValues (missing temp variable). The
 * fix is one sentence — type it yourself (zero-prompt budget). Do not
 * edit this file.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class SwapValuesTest {

    @Test
    void swap_exchangesEndElements() {
        int[] arr = { 10, 20, 30 };
        SwapValues.swap(arr, 0, 2);
        assertArrayEquals(new int[] { 30, 20, 10 }, arr);
    }

    @Test
    void swap_adjacentElements() {
        int[] arr = { 1, 2 };
        SwapValues.swap(arr, 0, 1);
        assertArrayEquals(new int[] { 2, 1 }, arr);
    }

    @Test
    void swap_sameIndex_isNoOp() {
        int[] arr = { 7, 8, 9 };
        SwapValues.swap(arr, 1, 1);
        assertArrayEquals(new int[] { 7, 8, 9 }, arr);
    }
}
