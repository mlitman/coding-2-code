// Rep6.java
// Chapter 7, Rep 6 — memoized Fibonacci. Two extra lines (cache check + store)
// turn exponential into linear. fib(90) returns in essentially 0 ms.
// (fib(93) overflows long; past that you would need BigInteger.)
// Run: java Rep6

import java.util.HashMap;
import java.util.Map;

public class Rep6 {
    static Map<Integer, Long> cache = new HashMap<>();

    public static long fib(int n) {
        if (n <= 1) return n;
        if (cache.containsKey(n)) return cache.get(n);
        long result = fib(n - 1) + fib(n - 2);
        cache.put(n, result);
        return result;
    }

    public static void main(String[] args) {
        for (int n : new int[]{40, 50, 60, 70, 80, 90}) {
            long start = System.currentTimeMillis();
            long val = fib(n);
            long ms = System.currentTimeMillis() - start;
            System.out.printf("fib(%d) = %d  (%d ms)%n", n, val, ms);
        }
    }
}
