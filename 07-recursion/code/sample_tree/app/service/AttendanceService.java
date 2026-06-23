package app.service;

import java.util.Collection;

// AttendanceService.java — a .java file under app/service/, a different
// subdirectory than app/model/, so the walker has to descend into siblings.
// Kept self-contained (no cross-package imports) so the file stands on its own.
public class AttendanceService {
    public int countPresent(Collection<String> present) {
        int n = 0;
        for (String name : present) {
            if (name != null && !name.isBlank()) {
                n++;
            }
        }
        return n;
    }
}
