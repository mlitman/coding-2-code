/*
 * Filter.java — Chapter 13, Rep 2 (Null returned where empty list expected).
 * Provided as-is for the diagnostic-prompt rep: when the input list is
 * empty, filter(...) returns null instead of an empty list. Deliberate
 * LOGIC bug — it compiles and runs.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Filter {

    public static List<String> filter(List<String> input, Predicate<String> keep) {
        // BUG: early return of null on empty input. Callers expect List.of().
        if (input.isEmpty()) {
            return null;
        }
        List<String> result = new ArrayList<>();
        for (String s : input) {
            if (keep.test(s)) {
                result.add(s);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(filter(List.of("apple", "apricot", "banana"), s -> s.startsWith("a")));
        System.out.println(filter(List.of(), s -> true)); // prints null, should print []
    }
}
