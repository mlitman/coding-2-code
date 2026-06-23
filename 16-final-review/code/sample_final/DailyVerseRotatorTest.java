// DailyVerseRotatorTest.java — the six JUnit 5 tests for the sample-final reference.
// Written BEFORE the production code (the test-first / P4 skill). Covers the public API:
// returns a verse, no repeat within a cycle, the cycle resets, versesRemaining decrements,
// resetCycle clears the cycle, and state persists across a fresh rotator instance.
// Reference solution for Chapter 16 §exercises. Requires JUnit 5 on the test classpath.

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class DailyVerseRotatorTest {

    private List<Verse> pool() {
        List<Verse> verses = new ArrayList<>();
        verses.add(new Verse("Psalm 23:1", "The LORD is my shepherd; I shall not want."));
        verses.add(new Verse("John 3:16",
                "For God so loved the world, that he gave his only Son."));
        verses.add(new Verse("Philippians 4:13",
                "I can do all things through him who strengthens me."));
        return verses;
    }

    @Test
    void nextReturnsAVerseFromThePool(@TempDir Path dir) throws IOException {
        DailyVerseRotator r = new DailyVerseRotator(pool(), dir.resolve("state.txt"));
        Verse v = r.next();
        assertNotNull(v);
        assertTrue(pool().contains(v), "returned verse should come from the pool");
    }

    @Test
    void noRepeatWithinACycle(@TempDir Path dir) throws IOException {
        DailyVerseRotator r = new DailyVerseRotator(pool(), dir.resolve("state.txt"));
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 3; i++) {
            seen.add(r.next().getReference());
        }
        assertEquals(3, seen.size(), "all three verses should be distinct within a cycle");
    }

    @Test
    void cycleResetsAfterAllShown(@TempDir Path dir) throws IOException {
        DailyVerseRotator r = new DailyVerseRotator(pool(), dir.resolve("state.txt"));
        for (int i = 0; i < 3; i++) {
            r.next();  // exhaust the cycle
        }
        // The fourth call must succeed (cycle resets) rather than throwing.
        Verse fourth = assertDoesNotThrow(r::next);
        assertNotNull(fourth);
        assertEquals(2, r.versesRemaining(),
                "after reset and one pick, two verses remain");
    }

    @Test
    void versesRemainingDecrements(@TempDir Path dir) throws IOException {
        DailyVerseRotator r = new DailyVerseRotator(pool(), dir.resolve("state.txt"));
        assertEquals(3, r.versesRemaining());
        r.next();
        assertEquals(2, r.versesRemaining());
        r.next();
        assertEquals(1, r.versesRemaining());
    }

    @Test
    void resetCycleMakesEveryVerseEligibleAgain(@TempDir Path dir) throws IOException {
        DailyVerseRotator r = new DailyVerseRotator(pool(), dir.resolve("state.txt"));
        r.next();
        r.next();
        assertEquals(1, r.versesRemaining());
        r.resetCycle();
        assertEquals(3, r.versesRemaining(), "resetCycle should make all verses eligible");
    }

    @Test
    void statePersistsAcrossInstances(@TempDir Path dir) throws IOException {
        Path state = dir.resolve("state.txt");
        DailyVerseRotator first = new DailyVerseRotator(pool(), state);
        Verse shown = first.next();
        // A brand-new rotator over the same state file must not re-show the same verse.
        DailyVerseRotator second = new DailyVerseRotator(pool(), state);
        assertEquals(2, second.versesRemaining(), "persisted state should carry over");
        Verse nextShown = second.next();
        assertNotEquals(shown.getReference(), nextShown.getReference(),
                "a verse shown in the first run should not repeat in the second");
    }
}
