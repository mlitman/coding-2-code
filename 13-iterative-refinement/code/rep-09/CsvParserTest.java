/*
 * CsvParserTest.java — Chapter 13, Rep 9. JUnit 5 test suite (6 tests).
 * Four unquoted-field tests pass; two quoted-field tests fail against the
 * provided CsvParser. The two failing tests fully specify the missing
 * behavior — this is the canonical P13 prompt shape. Do not edit.
 */
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CsvParserTest {

    @Test
    void parseRow_simpleFields() {
        assertEquals(List.of("a", "b", "c"), CsvParser.parseRow("a,b,c"));
    }

    @Test
    void parseRow_singleField() {
        assertEquals(List.of("hello"), CsvParser.parseRow("hello"));
    }

    @Test
    void parseRow_numericFields() {
        assertEquals(List.of("1", "2", "3"), CsvParser.parseRow("1,2,3"));
    }

    @Test
    void parseRow_emptyMiddleField() {
        assertEquals(List.of("a", "", "c"), CsvParser.parseRow("a,,c"));
    }

    @Test
    void parseRow_quotedFieldWithComma() {
        assertEquals(List.of("a", "b,c", "d"), CsvParser.parseRow("a,\"b,c\",d"));
    }

    @Test
    void parseRow_quotedFieldAtStart() {
        assertEquals(List.of("x,y", "z"), CsvParser.parseRow("\"x,y\",z"));
    }
}
