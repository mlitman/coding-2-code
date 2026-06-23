// FileBasics.java
// Chapter 6, Section 6.1 — the modern java.nio.file API at its simplest.
// Writes a string to hello.txt, reads it back, and prints it.
// Demonstrates Path.of, Files.writeString, and Files.readString.

import java.nio.file.Files;
import java.nio.file.Path;

public class FileBasics {
    public static void main(String[] args) throws Exception {
        Path p = Path.of("hello.txt");
        Files.writeString(p, "Grace and peace.\n");
        String contents = Files.readString(p);
        System.out.println(contents);
    }
}
