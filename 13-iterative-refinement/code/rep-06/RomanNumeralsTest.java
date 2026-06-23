/*
 * RomanNumeralsTest.java — Chapter 13, Rep 6. JUnit 5 test suite (6 tests).
 * The subtractive-notation tests (4, 9, 40) fail against the provided
 * RomanNumerals; the additive ones pass. Drive to green via prompts —
 * paste the failing test into the prompt (Template 4). Do not edit.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RomanNumeralsTest {

    @Test
    void toRoman_one_isI() {
        assertEquals("I", RomanNumerals.toRoman(1));
    }

    @Test
    void toRoman_ten_isX() {
        assertEquals("X", RomanNumerals.toRoman(10));
    }

    @Test
    void toRoman_four_isIV() {
        assertEquals("IV", RomanNumerals.toRoman(4));
    }

    @Test
    void toRoman_nine_isIX() {
        assertEquals("IX", RomanNumerals.toRoman(9));
    }

    @Test
    void toRoman_forty_isXL() {
        assertEquals("XL", RomanNumerals.toRoman(40));
    }

    @Test
    void toRoman_fourteen_isXIV() {
        assertEquals("XIV", RomanNumerals.toRoman(14));
    }
}
