// Reps4to5.java — "Read the Spec, Write the Code" (exercises.md Reps 4–5).
// The Javadoc specs are complete; the bodies are stubs for you to fill in.
// The provided stubs return the documented sentinel / a placeholder only so the
// file compiles — they do NOT yet satisfy the spec. Your rep is to implement
// each body so every postcondition holds. Provided as-is for the implement-to-spec reps.
import java.util.List;

public class Reps4to5 {

    /**
     * Returns the first index in {@code arr} where the value is strictly
     * greater than the given threshold, or {@code -1} if no such value exists.
     *
     * @param arr       the array to search; must not be null
     * @param threshold the value to compare against
     * @return the smallest index {@code i} such that {@code arr[i] > threshold},
     *         or {@code -1} if no element exceeds the threshold
     * @throws NullPointerException if {@code arr} is null
     */
    public static int firstIndexAbove(int[] arr, int threshold) {
        // TODO (Rep 4): implement to the spec above. Stub returns -1.
        return -1;
    }

    /**
     * Returns the most frequently occurring element in the list. If multiple
     * elements tie for the most occurrences, returns the one that appeared
     * earliest in the list.
     *
     * @param items the list to scan; must not be null and must not be empty
     * @return the most frequent element, with ties broken by first occurrence
     * @throws NullPointerException     if {@code items} is null
     * @throws IllegalArgumentException if {@code items} is empty
     */
    public static <T> T mostFrequent(List<T> items) {
        // TODO (Rep 5): implement to the spec above. Stub returns the first element.
        return items.get(0);
    }

    public static void main(String[] args) {
        // Hand-trace targets from exercises.md once you've implemented the bodies.
        System.out.println("firstIndexAbove({1,2,3,4}, 2) -> "
                + firstIndexAbove(new int[]{1, 2, 3, 4}, 2)); // spec wants 2
        System.out.println("mostFrequent([A,B,A])         -> "
                + mostFrequent(List.of("A", "B", "A")));       // spec wants A
    }
}
