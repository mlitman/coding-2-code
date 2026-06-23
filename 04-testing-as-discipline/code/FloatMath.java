// FloatMath.java
// Rep 8 ("Floating Point") target class — shown verbatim in exercises.md.
// Write tests for mean() and standardDeviation() using the THREE-argument
// assertEquals(expected, actual, tolerance) overload. Forgetting the tolerance
// is the classic floating-point testing mistake.
public class FloatMath {
    public static double mean(double[] values) {
        double total = 0;
        for (double v : values) total += v;
        return total / values.length;
    }

    public static double standardDeviation(double[] values) {
        double m = mean(values);
        double sumSquares = 0;
        for (double v : values) sumSquares += (v - m) * (v - m);
        return java.lang.Math.sqrt(sumSquares / values.length);
    }
}
