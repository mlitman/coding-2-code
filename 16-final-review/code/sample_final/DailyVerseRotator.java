/*
 * Project 14 — Capstone: Daily Verse Rotator (SAMPLE-FINAL reference solution)
 *
 * Tier targeted:     Normal
 * Time used:         49 minutes
 * Tests passing:     6/6
 * AI methods:        2 of 5 methods
 * Total prompts:     8
 * What I learned:    Pattern 4 (generator-with-state) is just persistence plus a "what's
 *                    already been shown" set — naming the pattern made the design obvious.
 *
 * This is the reference solution Chapter 16 (exercises.md) tells you to OPEN and compare
 * against your own timed run. It is the state-machine / generator-with-state core: it picks
 * the next not-yet-shown verse, tracks the cycle, resets when exhausted, and persists the
 * "shown" set to a text file so the cycle survives across program runs.
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DailyVerseRotator {

    private final List<Verse> all;
    private final Path stateFile;
    private final Set<String> shown = new LinkedHashSet<>();

    /**
     * @param all       the full pool of verses (must be non-empty)
     * @param stateFile the text file in which the "already shown" references are persisted
     */
    public DailyVerseRotator(List<Verse> all, Path stateFile) throws IOException {
        if (all == null || all.isEmpty()) {
            throw new IllegalArgumentException("verse pool must not be empty");
        }
        this.all = new ArrayList<>(all);
        this.stateFile = stateFile;
        loadState();
    }

    /**
     * Returns the next verse that has not been shown this cycle. If every verse has been
     * shown, the cycle resets first, so next() never throws on a non-empty pool.
     * State is persisted before the verse is returned, so a crash after display still
     * records that the verse was used.
     */
    public Verse next() {
        if (shown.size() >= all.size()) {
            shown.clear();
        }
        Verse picked = null;
        for (Verse v : all) {
            if (!shown.contains(v.getReference())) {
                picked = v;
                break;
            }
        }
        // Defensive: a non-empty pool with a cleared "shown" set always yields a verse.
        if (picked == null) {
            throw new IllegalStateException("no verse available (pool corrupted?)");
        }
        shown.add(picked.getReference());
        persist();
        return picked;
    }

    /** How many verses remain before the current cycle resets. */
    public int versesRemaining() {
        return all.size() - shown.size();
    }

    /** Clears the cycle so every verse is eligible again, and persists the empty state. */
    public void resetCycle() {
        shown.clear();
        persist();
    }

    // ---- persistence (the I/O boundary; exceptions handled deliberately) ----

    private void loadState() throws IOException {
        if (!Files.exists(stateFile)) {
            return;  // first run: nothing shown yet
        }
        for (String line : Files.readAllLines(stateFile)) {
            String ref = line.strip();
            if (!ref.isEmpty()) {
                shown.add(ref);
            }
        }
    }

    private void persist() {
        try {
            Files.write(stateFile, new ArrayList<>(shown));
        } catch (IOException e) {
            // Persistence failure must not crash the display; surface it, keep going.
            System.err.println("Warning: could not save rotation state: " + e.getMessage());
        }
    }

    // ---- end-to-end entry point ----

    public static void main(String[] args) throws IOException {
        Path csv = Path.of(args.length > 0 ? args[0] : "verses.csv");
        Path state = Path.of(args.length > 1 ? args[1] : "verse_state.txt");
        List<Verse> verses = VerseLoader.load(csv);
        DailyVerseRotator rotator = new DailyVerseRotator(verses, state);
        Verse today = rotator.next();
        System.out.println("Today's verse:");
        System.out.println("  " + today);
        System.out.println("(" + rotator.versesRemaining()
                + " verse(s) left before the cycle resets)");
    }
}
