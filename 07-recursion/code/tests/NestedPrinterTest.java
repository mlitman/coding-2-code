/*
 * NestedPrinterTest.java — STARTER JUnit 5 harness for Project 7, Problem 3.
 *
 * A starter, not a solution. NestedPrinter.pretty renders a Map<String,Object>
 * one entry per line, 2 spaces of indent per depth level; nested maps recurse;
 * scalars print as "key: value"; a null value prints "key: null". The exact
 * line/whitespace contract is yours to pin down — write the assertions to match
 * the choices you document. You write NestedPrinter.java; this file tests it.
 * Run it per Appendix B.
 */
import org.junit.jupiter.api.Test;
import java.util.LinkedHashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NestedPrinterTest {

    @Test
    void flatScalarsNoIndent() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("name", "Ada");
        m.put("age", 36);
        m.put("active", true);
        String out = NestedPrinter.pretty(m);
        // TODO: assert three lines, none indented, each "key: value".
        assertTrue(out.contains("name: Ada"));
    }

    @Test
    void oneNestedMapIndentsChildren() {
        Map<String, Object> child = new LinkedHashMap<>();
        child.put("city", "Geneva");
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("address", child);
        String out = NestedPrinter.pretty(m);
        // TODO: assert a parent line "address:" then a child line indented 2 spaces.
        assertTrue(out.contains("  city: Geneva"), "child should be indented 2 spaces");
    }

    @Test
    void twoLevelsDeepIndentsFour() {
        // TODO: build a map nested two levels deep and assert the deepest line
        // begins with four spaces.
    }

    @Test
    void emptyMapDocumentedBehavior() {
        // TODO: assert pretty(empty) is "" (or one trailing newline) — match what
        // you documented.
    }

    @Test
    void nullValueDoesNotCrash() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("middleName", null);
        assertEquals("middleName: null", NestedPrinter.pretty(m).trim());
    }
}
