// Rep4.java
// Chapter 7, Rep 4 — recursive GCD via the Euclidean algorithm.
// Note: this version assumes non-negative inputs (see the rep's question about
// gcd(-48, 18)). Project 7's GcdSolver adds the validation guard.
// Run: java Rep4

public class Rep4 {
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        int[][] pairs = {{48, 18}, {100, 75}, {17, 13}, {1071, 462}, {0, 5}};
        for (int[] p : pairs) {
            System.out.println("gcd(" + p[0] + ", " + p[1] + ") = " + gcd(p[0], p[1]));
        }
    }
}
