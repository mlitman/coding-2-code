// Rep3.java
// Chapter 7, Rep 3 — power two ways. pow decrements by one; powFast halves the
// exponent when it is even, so its recursion depth grows logarithmically.
// Run: java Rep3

public class Rep3 {
    public static long pow(long x, int n) {
        if (n == 0) return 1;
        return x * pow(x, n - 1);
    }

    public static long powFast(long x, int n) {
        if (n == 0) return 1;
        if (n % 2 == 0) return powFast(x * x, n / 2);
        return x * powFast(x, n - 1);
    }

    public static void main(String[] args) {
        System.out.println("pow(2, 10) = " + pow(2, 10));
        System.out.println("powFast(2, 10) = " + powFast(2, 10));
        System.out.println("powFast(2, 30) = " + powFast(2, 30));
    }
}
