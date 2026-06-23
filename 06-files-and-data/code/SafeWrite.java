// SafeWrite.java
// Chapter 6, Section 6.6 — the atomic write ("write-then-rename") pattern.
// Writes to a sibling .tmp file, then atomically moves it over the target so
// a mid-write crash can never corrupt the previous good copy.

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class SafeWrite {
    public static void writeAtomic(Path target, String contents) throws Exception {
        Path tmp = target.resolveSibling(target.getFileName() + ".tmp");
        Files.writeString(tmp, contents);
        Files.move(tmp, target, StandardCopyOption.REPLACE_EXISTING,
                   StandardCopyOption.ATOMIC_MOVE);
    }
}
