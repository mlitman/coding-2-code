// MeanExample.java — the §2.3 Javadoc example.
// A fully-specified mean() method. Use it to study what a "good" first
// sentence, @param/@return/@throws set, and {@code}/{@link} usage look like.
public class MeanExample {

    /**
     * Computes the average of the array. Returns NaN if the array is empty.
     *
     * The average is calculated as the sum of all elements divided by the count.
     * Overflow is not detected; callers with very large arrays of large values
     * should consider {@link Math#fma} or a wider accumulator.
     *
     * @param values the array of values; must not be null
     * @return the arithmetic mean, or {@code Double.NaN} if {@code values.length == 0}
     * @throws NullPointerException if {@code values} is null
     */
    public static double mean(double[] values) {
        if (values.length == 0) return Double.NaN;
        double total = 0;
        for (double v : values) total += v;
        return total / values.length;
    }

    public static void main(String[] args) {
        System.out.println("mean({2,4,6}) -> " + mean(new double[]{2, 4, 6})); // 4.0
        System.out.println("mean({})      -> " + mean(new double[]{}));         // NaN
    }
}
