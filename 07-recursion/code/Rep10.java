// Rep10.java
// Chapter 7, Rep 10 — iterative directory walker using an explicit ArrayDeque
// as a stack. Same output as Rep8's recursive version; this is essentially
// simulating recursion by hand, which is the insight the rep is after.
// Run: java Rep10   (walks the current directory ".")

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Rep10 {
    public static void findJavaFiles(Path root) throws IOException {
        Deque<Path> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Path dir = stack.pop();
            if (!Files.isDirectory(dir)) continue;
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
                for (Path child : stream) {
                    if (Files.isDirectory(child)) {
                        stack.push(child);
                    } else if (child.toString().endsWith(".java")) {
                        System.out.println(child);
                    }
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        findJavaFiles(Path.of("."));
    }
}
