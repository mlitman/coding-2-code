// FastFib.java
// Chapter 7, §7.8 — memoized Fibonacci. Caches each result the first time it
// is computed, turning the exponential naive recursion into linear time.
// Run: java FastFib

import java.util.HashMap;
import java.util.Map;

public class FastFib {
    private static final Map<Integer, Long> CACHE = new HashMap<>();

    public static long fib(int n) {
        if (n <= 1) return n;
        if (CACHE.containsKey(n)) return CACHE.get(n);
        long result = fib(n - 1) + fib(n - 2);
        CACHE.put(n, result);
        return result;
    }

    public static void main(String[] args) {
        for (int n : new int[]{10, 20, 50, 90}) {
            System.out.println("fib(" + n + ") = " + fib(n));
        }
    }
}
