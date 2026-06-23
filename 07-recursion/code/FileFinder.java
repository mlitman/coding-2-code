// FileFinder.java
// Chapter 7, §7.5 — the hand-rolled recursive directory walker shown in the
// chapter. Prints every .java file under a given root directory.
// Run: java FileFinder [dir]   (defaults to the current directory ".")

import java.io.IOException;
import java.nio.file.*;

public class FileFinder {
    public static void findJavaFiles(Path dir) throws IOException {
        if (!Files.isDirectory(dir)) return;          // base case (sort of)
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path child : stream) {
                if (Files.isDirectory(child)) {
                    findJavaFiles(child);              // recurse
                } else if (child.toString().endsWith(".java")) {
                    System.out.println(child);
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path root = Path.of(args.length > 0 ? args[0] : ".");
        findJavaFiles(root);
    }
}
