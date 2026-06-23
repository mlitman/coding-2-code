/*
 * JavaFinderTest.java — STARTER JUnit 5 harness for Project 7, Problem 2.
 *
 * A starter, not a solution. The hardest test is the fixture test: point it at
 * the sample_tree/ folder (from Setup) wherever you placed it and assert the
 * SEVEN sorted relative paths, no decoys. The constant below is exactly the
 * expected order from the project spec — fill in the assertion. You write
 * JavaFinder.java; this file tests it. Run it per Appendix B.
 */
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JavaFinderTest {

    // The seven files findJavaFiles should return for sample_tree/, in order
    // (relative to the tree root). Capital App.java sorts before lowercase app/.
    static final List<String> EXPECTED = List.of(
        "App.java",
        "app/model/Member.java",
        "app/model/Ministry.java",
        "app/service/AttendanceService.java",
        "app/util/Dates.java",
        "app/util/StringHelpers.java",
        "test/AppTest.java"
    );

    @Test
    void findsSevenInSampleTree() throws IOException {
        Path root = Paths.get("sample_tree"); // adjust if you placed it under data/
        List<Path> found = JavaFinder.findJavaFiles(root);
        // TODO: assert there are exactly seven results, that converting each to a
        // path relative to `root` (root.relativize(p), with '/' separators) equals
        // EXPECTED in order, and that none of the non-.java decoys appear.
        assertEquals(7, found.size(), "expected exactly seven .java files");
    }

    @Test
    void singleJavaFileReturnsSingleton() throws IOException {
        Path tmp = Files.createTempFile("Solo", ".java");
        try {
            List<Path> found = JavaFinder.findJavaFiles(tmp);
            assertEquals(1, found.size());
        } finally {
            Files.deleteIfExists(tmp);
        }
    }

    @Test
    void singleNonJavaFileReturnsEmpty() throws IOException {
        Path tmp = Files.createTempFile("notes", ".txt");
        try {
            assertTrue(JavaFinder.findJavaFiles(tmp).isEmpty());
        } finally {
            Files.deleteIfExists(tmp);
        }
    }

    @Test
    void missingRootThrows() {
        // Document and match whatever your implementation throws (the spec suggests
        // NoSuchFileException). Adjust the expected type if you wrap it differently.
        assertThrows(NoSuchFileException.class,
            () -> JavaFinder.findJavaFiles(Paths.get("definitely-not-here-12345")));
    }

    // TODO: a fifth test of your choosing (e.g. an empty directory returns empty).
}
