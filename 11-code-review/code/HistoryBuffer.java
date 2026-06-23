// HistoryBuffer.java — bug-hunt-2 for Project 11 (Theme: data structure).
// Spec the AI was given: "A fixed-capacity circular buffer that keeps the last N items
// added, in insertion order (oldest first). add(x) appends; once full, the oldest item
// is overwritten. toList() returns the current contents oldest-first. size() returns the
// number of items currently held (never more than capacity). Capacity must be >= 1."
// Provided as-is for the bug hunt — contains planted AI-shaped bugs. Do NOT clean it up.
import java.util.ArrayList;
import java.util.List;

public class HistoryBuffer<T> {
    private final Object[] data;
    private final int capacity;
    private int start;   // index of the oldest item
    private int count;   // number of items currently held

    public HistoryBuffer(int capacity) {
        // Planted bug (off-by-one / boundary): the spec says capacity must be >= 1,
        // but this guard allows 0, which yields a zero-length array and a divide-by-zero
        // in add() the first time anything is added.
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        this.capacity = capacity;
        this.data = new Object[capacity];
        this.start = 0;
        this.count = 0;
    }

    public void add(T item) {
        int index = (start + count) % capacity;
        data[index] = item;
        if (count < capacity) {
            count++;
        } else {
            // Buffer full: overwrite oldest, advance start.
            start = (start + 1) % capacity;
        }
    }

    public int size() {
        return count;
    }

    @SuppressWarnings("unchecked")
    public List<T> toList() {
        List<T> out = new ArrayList<>();
        // Planted bug (off-by-one): loop runs to count inclusive, reading one element
        // past the live region and returning a stale/duplicate entry.
        for (int i = 0; i <= count; i++) {
            int index = (start + i) % capacity;
            out.add((T) data[index]);
        }
        return out;
    }

    public static void main(String[] args) {
        HistoryBuffer<String> buf = new HistoryBuffer<>(3);
        buf.add("a");
        buf.add("b");
        buf.add("c");
        buf.add("d"); // should evict "a"
        System.out.println(buf.toList() + " size=" + buf.size());
    }
}
