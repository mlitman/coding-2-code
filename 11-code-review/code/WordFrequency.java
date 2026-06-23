// WordFrequency.java — bug-hunt-3 for Project 11 (Theme: collections).
// Spec the AI was given: "Given a list of sentences, count how often each word appears
// (case-insensitive; split on whitespace; ignore empty tokens). Return the words sorted
// by frequency, most frequent first; ties broken alphabetically. A null list is rejected;
// a null sentence is skipped."
// Provided as-is for the bug hunt — contains planted AI-shaped bugs. Do NOT clean it up.
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordFrequency {

    public static class Entry {
        public final String word;
        public final int count;
        public Entry(String word, int count) {
            this.word = word;
            this.count = count;
        }
        @Override
        public String toString() {
            return word + "=" + count;
        }
    }

    public static List<Entry> rank(List<String> sentences) {
        Map<String, Integer> counts = new HashMap<>();
        for (String sentence : sentences) {
            if (sentence == null) {
                continue;
            }
            // Planted bug (plausible-but-wrong): split(" ") on a single literal space
            // produces empty tokens for runs of spaces, and those empty strings get
            // counted as a "word". The spec says ignore empty tokens.
            String[] words = sentence.split(" ");
            for (String w : words) {
                // Planted bug (plausible-but-wrong / convention drift): the spec says
                // case-insensitive, but the key is the raw token, so "The" and "the"
                // are counted as two different words.
                Integer current = counts.get(w);
                if (current == null) {
                    counts.put(w, 1);
                } else {
                    counts.put(w, current + 1);
                }
            }
        }

        List<Entry> entries = new ArrayList<>();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            entries.add(new Entry(e.getKey(), e.getValue()));
        }
        // Sort by count descending. (Ties are NOT broken alphabetically here — another
        // gap vs. the spec a careful reviewer should flag.)
        entries.sort(Comparator.comparingInt((Entry e) -> e.count).reversed());
        return entries;
    }

    public static void main(String[] args) {
        List<String> sentences = new ArrayList<>();
        sentences.add("the cat sat on the mat");
        sentences.add("The dog  sat");
        for (Entry e : rank(sentences)) {
            System.out.println(e);
        }
    }
}
