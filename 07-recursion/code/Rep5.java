// Rep5.java
// Chapter 7, Rep 5 — naive (un-memoized) Fibonacci. Watch the runtime explode
// between n=40 and n=44: this is the cost of exponential redundant recursion.
// Run: java Rep5

public class Rep5 {
    public static long fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        for (int n : new int[]{10, 20, 30, 40, 42, 44}) {
            long start = System.currentTimeMillis();
            long val = fib(n);
            long ms = System.currentTimeMillis() - start;
            System.out.printf("fib(%d) = %d  (%d ms)%n", n, val, ms);
        }
    }
}
