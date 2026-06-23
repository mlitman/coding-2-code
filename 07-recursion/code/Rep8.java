// Rep8.java
// Chapter 7, Rep 8 — recursive directory walker by hand. Prints every .java
// file under the given root. The empty for-loop is the implicit base case.
// Run: java Rep8   (walks the current directory ".")

import java.io.IOException;
import java.nio.file.*;

public class Rep8 {
    public static void findJavaFiles(Path dir) throws IOException {
        if (!Files.isDirectory(dir)) return;
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path child : stream) {
                if (Files.isDirectory(child)) {
                    findJavaFiles(child);
                } else if (child.toString().endsWith(".java")) {
                    System.out.println(child);
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Path root = Path.of(".");        // current directory
        findJavaFiles(root);
    }
}
