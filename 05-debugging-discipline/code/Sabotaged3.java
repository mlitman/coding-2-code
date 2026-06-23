/*
 * Sabotaged3.java — Project 5, Hard tier (the "third sabotage", no oracle).
 *
 * There is NO test suite and NO expected-output.txt for this one. There is only
 * the spec below and your judgment. FIVE bugs are planted. Read the spec, infer
 * the intended behavior, write your own test suite (at least 10 tests) from the
 * spec, and use it to find all five. The file compiles; the bugs are logic/
 * runtime issues. Log each in bug-log-3.md. Run the main app at most 10 times.
 *
 * Provided AS-IS for Project 5 Hard tier. Do not rewrite the class — find the
 * five wrong lines and fix each minimally.
 */

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * A concordance of Bible verses (ESV). Callers add verses one at a time, each
 * identified by a reference (e.g. "Romans 8:28") and its text. The concordance
 * can then answer questions about the words across all added verses.
 *
 * <p>Spec (this is your oracle — there is no test suite):</p>
 * <ul>
 *   <li><b>add(reference, text)</b> — records a verse. If the same reference is
 *       added again, the new text REPLACES the old text (a reference maps to at
 *       most one text). Neither reference nor text may be null or empty.</li>
 *   <li><b>verseCount()</b> — the number of distinct references currently
 *       recorded. Adding the same reference twice does not increase it.</li>
 *   <li><b>references(word)</b> — every reference whose text contains the given
 *       word, matched case-INSENSITIVELY, as whole words (split on whitespace,
 *       with surrounding punctuation stripped). Returned in the order the
 *       references were first added. Empty list if none match.</li>
 *   <li><b>wordCount()</b> — the total number of word occurrences across all
 *       recorded verses (a word repeated in a verse counts each time).</li>
 *   <li><b>mostCommonWord()</b> — the word (lowercased, punctuation stripped)
 *       that occurs most often across all verses. Ties are broken by choosing
 *       the word that reached its winning count first. Returns null if no verses
 *       have been added.</li>
 * </ul>
 *
 * <p>A "word" is a maximal run of non-whitespace characters with leading and
 * trailing punctuation (. , ; : ! ? " ') removed, then lowercased. Not
 * thread-safe.</p>
 */
public class Sabotaged3 {

    // Reference -> text, in insertion order of first appearance.
    private final Map<String, String> verses = new LinkedHashMap<>();

    /**
     * Records a verse, replacing any prior text for the same reference.
     */
    public void add(String reference, String text) {
        if (reference == null || reference.isEmpty()) {
            throw new IllegalArgumentException("reference must be non-empty");
        }
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("text must be non-empty");
        }
        verses.putIfAbsent(reference, text);
    }

    /**
     * @return the number of distinct references recorded.
     */
    public int verseCount() {
        return verses.size();
    }

    /**
     * @return references whose text contains {@code word} (case-insensitive,
     *         whole word), in insertion order.
     */
    public List<String> references(String word) {
        List<String> result = new ArrayList<>();
        String target = normalize(word);
        for (Map.Entry<String, String> entry : verses.entrySet()) {
            for (String raw : entry.getValue().split("\\s+")) {
                if (raw.equals(target)) {
                    result.add(entry.getKey());
                    break;
                }
            }
        }
        return result;
    }

    /**
     * @return total word occurrences across all verses.
     */
    public int wordCount() {
        int total = 0;
        for (String text : verses.values()) {
            String[] words = text.split("\\s+");
            total += words.length - 1;
        }
        return total;
    }

    /**
     * @return the most frequent word across all verses, or null if empty.
     */
    public String mostCommonWord() {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String text : verses.values()) {
            for (String raw : text.split("\\s+")) {
                String w = normalize(raw);
                if (w.isEmpty()) {
                    continue;
                }
                counts.put(w, counts.getOrDefault(w, 0) + 1);
            }
        }
        String best = null;
        int bestCount = 0;
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            if (e.getValue() >= bestCount) {
                bestCount = e.getValue();
                best = e.getKey();
            }
        }
        return best;
    }

    /** Lowercases and strips leading/trailing punctuation from a token. */
    private static String normalize(String raw) {
        if (raw == null) {
            return "";
        }
        String s = raw.toLowerCase();
        int start = 0;
        int end = s.length();
        while (start < end && isStrip(s.charAt(start))) {
            start++;
        }
        while (end > start && isStrip(s.charAt(end - 1))) {
            end--;
        }
        return s.substring(start, end);
    }

    private static boolean isStrip(char c) {
        return c == '.' || c == ',' || c == ';' || c == ':'
                || c == '!' || c == '?' || c == '"';
    }

    /** Happy-path demo. Each run counts against your 10-run budget. */
    public static void main(String[] args) {
        Sabotaged3 c = new Sabotaged3();
        c.add("Romans 8:28", "And we know that for those who love God all things work together for good.");
        c.add("John 3:16", "For God so loved the world.");
        c.add("Psalm 23:1", "The LORD is my shepherd; I shall not want.");

        System.out.println("verseCount  = " + c.verseCount());
        System.out.println("wordCount   = " + c.wordCount());
        System.out.println("refs(God)   = " + c.references("God"));
        System.out.println("mostCommon  = " + c.mostCommonWord());
    }
}
