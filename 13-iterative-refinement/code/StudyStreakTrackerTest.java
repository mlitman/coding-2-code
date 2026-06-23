/*
 * StudyStreakTrackerTest.java — Project 13 JUnit 5 test suite.
 *
 * 12 tests. Against the provided (RED) StudyStreakTracker, FIVE fail and
 * SEVEN pass. Each failing test targets exactly one of the five planted
 * bugs. Drive the implementation to green by prompting an AI assistant.
 * NEVER edit this file — not formatting, not imports, not whitespace.
 */
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudyStreakTrackerTest {

    // ----- Passing tests (7) -----

    @Test
    void getCurrentStreak_initiallyZero() {
        StudyStreakTracker t = new StudyStreakTracker();
        assertEquals(0, t.getCurrentStreak());
    }

    @Test
    void recordCheckIn_firstDay_streakIsOne() {
        StudyStreakTracker t = new StudyStreakTracker();
        t.recordCheckIn(LocalDate.of(2026, 5, 24));
        assertEquals(1, t.getCurrentStreak());
    }

    @Test
    void getTotalCheckIns_countsAllEntries() {
        StudyStreakTracker t = new StudyStreakTracker();
        t.recordCheckIn(LocalDate.of(2026, 5, 24));
        t.recordCheckIn(LocalDate.of(2026, 5, 25));
        t.recordCheckIn(LocalDate.of(2026, 5, 26));
        assertEquals(3, t.getTotalCheckIns());
    }

    @Test
    void parseCheckInDate_parsesMonthAndDay() {
        LocalDate d = StudyStreakTracker.parseCheckInDate("2026-05-24");
        assertEquals(5, d.getMonthValue());
        assertEquals(24, d.getDayOfMonth());
    }

    @Test
    void longestStreak_emptyTracker_isZero() {
        StudyStreakTracker t = new StudyStreakTracker();
        assertEquals(0, t.longestStreak());
    }

    @Test
    void formatStreak_plural_usesDays() {
        assertEquals("5 days", StudyStreakTracker.formatStreak(5));
    }

    @Test
    void daysSince_noCheckIns_isZero() {
        StudyStreakTracker t = new StudyStreakTracker();
        assertEquals(0L, t.daysSince(LocalDate.of(2026, 5, 1)));
    }

    // ----- Failing tests (5) — one per planted bug -----

    @Test
    void recordCheckIn_consecutiveDays_advancesStreak() {
        // Bug #1: consecutive days should advance the streak to 3.
        StudyStreakTracker t = new StudyStreakTracker();
        t.recordCheckIn(LocalDate.of(2026, 5, 24));
        t.recordCheckIn(LocalDate.of(2026, 5, 25));
        t.recordCheckIn(LocalDate.of(2026, 5, 26));
        assertEquals(3, t.getCurrentStreak());
    }

    @Test
    void parseCheckInDate_keepsFourDigitYear() {
        // Bug #2: the year must remain 2026, not be truncated to 26.
        LocalDate d = StudyStreakTracker.parseCheckInDate("2026-05-24");
        assertEquals(LocalDate.of(2026, 5, 24), d);
    }

    @Test
    void longestStreak_acrossRun_isFullLength() {
        // Bug #3: a 3-day run should report 3, not 2.
        StudyStreakTracker t = new StudyStreakTracker();
        t.recordCheckIn(LocalDate.of(2026, 5, 24));
        t.recordCheckIn(LocalDate.of(2026, 5, 25));
        t.recordCheckIn(LocalDate.of(2026, 5, 26));
        assertEquals(3, t.longestStreak());
    }

    @Test
    void daysSince_pastDate_isNonNegative() {
        // Bug #4: 5 whole days separate May 1 from the May 6 check-in.
        StudyStreakTracker t = new StudyStreakTracker();
        t.recordCheckIn(LocalDate.of(2026, 5, 6));
        assertEquals(5L, t.daysSince(LocalDate.of(2026, 5, 1)));
    }

    @Test
    void formatStreak_singular_usesDay() {
        // Bug #5: a streak of 1 should read "1 day", not "1 days".
        assertEquals("1 day", StudyStreakTracker.formatStreak(1));
    }
}
