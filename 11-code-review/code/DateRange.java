// DateRange.java — bug-hunt-4 for Project 11 (Theme: domain logic).
// Spec the AI was given: "An inclusive date range [start, end] over java.time.LocalDate.
// The constructor rejects a null endpoint and rejects start after end. contains(d) is true
// when start <= d <= end (inclusive on BOTH ends). overlaps(other) is true when the two
// ranges share at least one day. lengthInDays() returns the number of days the range spans,
// counting both endpoints (so [Jan 1, Jan 1] has length 1)."
// Provided as-is for the bug hunt — contains planted AI-shaped bugs. Do NOT clean it up.
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateRange {
    private final LocalDate start;
    private final LocalDate end;

    public DateRange(LocalDate start, LocalDate end) {
        // Planted bug (null-handling): only `start` is null-checked; a null `end`
        // slips through and NPEs later in isAfter/until instead of being rejected here.
        if (start == null) {
            throw new NullPointerException("start");
        }
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("start must not be after end");
        }
        this.start = start;
        this.end = end;
    }

    public boolean contains(LocalDate d) {
        // Planted bug (off-by-one / boundary): the spec says inclusive on BOTH ends,
        // but using isBefore(end) makes the end date itself NOT contained.
        return !d.isBefore(start) && d.isBefore(end);
    }

    public boolean overlaps(DateRange other) {
        // Two inclusive ranges overlap unless one ends before the other starts.
        return !this.end.isBefore(other.start) && !other.end.isBefore(this.start);
    }

    public long lengthInDays() {
        // Planted bug (off-by-one): ChronoUnit.DAYS.between is exclusive of the end,
        // so for an inclusive range counting both endpoints this is short by one.
        // [Jan 1, Jan 1] returns 0 here; the spec says it should return 1.
        return ChronoUnit.DAYS.between(start, end);
    }

    public static void main(String[] args) {
        DateRange r = new DateRange(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 10));
        System.out.println("contains Jan 10? " + r.contains(LocalDate.of(2026, 1, 10)));
        System.out.println("length = " + r.lengthInDays());
    }
}
