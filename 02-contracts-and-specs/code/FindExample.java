// FindExample.java — the §2.2 "specification, written down" example.
// Shows the same linear-search method twice: once with no Javadoc (the
// black-hole version a caller cannot reason about) and once with a full
// contract. Read the spec, then confirm the body keeps every promise it makes.
public class FindExample {

    /**
     * Returns the index of the first occurrence of the given target in the array.
     *
     * @param arr    the array to search; must not be null
     * @param target the value to search for
     * @return the smallest index {@code i} such that {@code arr[i] == target},
     *         or {@code -1} if no such index exists
     * @throws NullPointerException if {@code arr} is null
     */
    public int find(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        FindExample ex = new FindExample();
        int[] data = {7, 3, 9, 3, 1};
        System.out.println("find(data, 3)  -> " + ex.find(data, 3));   // 1 (first occurrence)
        System.out.println("find(data, 99) -> " + ex.find(data, 99));  // -1 (not found)
    }
}
