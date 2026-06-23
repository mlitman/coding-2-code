// Rep1.java
// Chapter 7, Rep 1 — recursive factorial. Hand-trace factorial(4) on paper and
// confirm it lands on 24. Base case first: factorial(0) and factorial(1) are 1.
// Run: java Rep1

public class Rep1 {
    public static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        for (int i = 0; i <= 6; i++) {
            System.out.println(i + "! = " + factorial(i));
        }
    }
}
