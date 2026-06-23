package app.util;

import java.time.LocalDate;

// Dates.java — one of two .java files in app/util/. The util directory
// also contains a non-.java file (config.properties is one level up, in app/),
// so the walker must keep .java files and skip everything else.
public class Dates {
    public static boolean isSunday(LocalDate date) {
        return date.getDayOfWeek() == java.time.DayOfWeek.SUNDAY;
    }
}
