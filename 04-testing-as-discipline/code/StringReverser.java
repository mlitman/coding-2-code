// StringReverser.java
// Rep 11 ("Make a Test That Catches a Subtle Bug") target — shown verbatim in exercises.md.
// Provided as-is for the Rep 11 debugging exercise: reverse() has a DELIBERATE
// off-by-one bug (it reads/writes chars[n - i] instead of chars[n - 1 - i]),
// which throws ArrayIndexOutOfBoundsException at runtime. Find it WITHOUT running
// it, write a JUnit test that catches it, then fix it. Do NOT "fix" it before
// you have written the failing test — that is the rep.
public class StringReverser {
    public static String reverse(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;
        for (int i = 0; i < n / 2; i++) {
            char tmp = chars[i];
            chars[i] = chars[n - i];
            chars[n - i] = tmp;
        }
        return new String(chars);
    }
}
