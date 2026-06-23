// VerseLookup.java — Project 3 brittle starter.
// Reads a CSV of Bible verses (reference,text), looks up a reference from stdin,
// loops until the user types "quit". Provided as-is for Project 3 (The Robust Refactor):
// it works on the happy path but crashes / misbehaves on bad input. Do not "fix" it here —
// refactoring it is the assignment. (Scripture quotations: ESV.)

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VerseLookup {

    // A single verse: a reference like "Romans 8:28" and its text.
    static class Verse {
        String reference;
        String text;

        Verse(String reference, String text) {
            this.reference = reference;
            this.text = text;
        }
    }

    // Loads every verse from the CSV file at the given path.
    // BUG: declares nothing, closes nothing reliably, and lets any IO failure
    // blow up the caller with an uncaught exception.
    static List<Verse> loadVerses(String path) {
        List<Verse> verses = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(path));
            String line;
            while ((line = reader.readLine()) != null) {
                // BUG: assumes every line splits into exactly two fields.
                // A malformed line (no comma) makes parts[1] throw
                // ArrayIndexOutOfBoundsException and crash the whole load.
                String[] parts = line.split(",");
                Verse v = new Verse(parts[0], parts[1]);
                verses.add(v);
            }
            reader.close();
        } catch (Exception e) {
            // BUG: catches everything and swallows it. The caller is told
            // nothing — it just gets a half-loaded (or empty) list and no
            // idea anything went wrong.
        }
        return verses;
    }

    // Finds the verse matching the reference the user typed.
    // BUG: uses startsWith, so "Romans 8:2" matches "Romans 8:28" (and also
    // "Romans 8:2" itself) — it returns the FIRST near-match, which is often
    // the wrong verse. Returns null when nothing matches.
    static Verse findVerse(List<Verse> verses, String reference) {
        for (Verse v : verses) {
            if (v.reference.startsWith(reference)) {
                return v;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // BUG: hard-coded filename; if verses.csv is missing, loadVerses
        // swallows the error and we run forever against an empty list.
        String dataFile = "verses.csv";
        List<Verse> verses = loadVerses(dataFile);
        System.out.println("Loaded " + verses.size() + " verses.");

        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a verse reference (or 'quit'): ");
            String reference = in.nextLine();

            // BUG: no check for empty input. An empty string makes findVerse
            // match the FIRST verse via startsWith(""), printing a wrong verse
            // instead of asking again.
            if (reference.equals("quit")) {
                break;
            }

            Verse v = findVerse(verses, reference);
            // BUG: if v is null, v.text throws NullPointerException and crashes
            // the whole program instead of saying "not found".
            System.out.println(v.reference + " — " + v.text);
        }

        in.close();
        System.out.println("Goodbye.");
    }
}
