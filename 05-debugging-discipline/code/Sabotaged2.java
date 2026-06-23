/*
 * Sabotaged2.java — Project 5, Medium tier (the "second sabotage").
 *
 * A working ScoreBook (records numeric scores, reports simple statistics) that a
 * senior engineer broke by planting THREE SUBTLER bugs. These do NOT crash and
 * do NOT produce obviously wrong output on the happy path — they only show up on
 * edge cases or unusual inputs (an empty book, a boundary value, a sign, a stray
 * space). The file compiles. Same five-run budget; log in bug-log-2.md.
 *
 * Provided AS-IS for Project 5 Medium tier. Find the three subtle bugs, document
 * each, fix minimally, and add a regression test that fails before and passes
 * after. Only three lines are actually wrong — do not rewrite the rest.
 */

import java.util.ArrayList;
import java.util.List;

/**
 * Records integer scores (0–100) and reports simple statistics. Not thread-safe.
 */
public class Sabotaged2 {

    private final List<Integer> scores = new ArrayList<>();

    /**
     * Records a score.
     *
     * @param score a value in the inclusive range 0–100
     * @throws IllegalArgumentException if score is outside 0–100
     */
    public void record(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("score out of range: " + score);
        }
        scores.add(score);
    }

    /**
     * Returns the number of scores recorded.
     *
     * @return the count of recorded scores
     */
    public int count() {
        return scores.size();
    }

    /**
     * Returns the highest recorded score.
     *
     * @return the maximum score, or 0 if no scores have been recorded
     */
    public int highest() {
        int best = 0;
        for (int s : scores) {
            if (s > best) {
                best = s;
            }
        }
        return best;
    }

    /**
     * Returns the lowest recorded score.
     *
     * @return the minimum score, or 0 if no scores have been recorded
     */
    public int lowest() {
        int worst = 0;
        for (int s : scores) {
            if (s < worst) {
                worst = s;
            }
        }
        return worst;
    }

    /**
     * Returns the number of passing scores. A score passes if it is 60 or above.
     *
     * @return the count of scores greater than or equal to 60
     */
    public int passingCount() {
        int passing = 0;
        for (int s : scores) {
            if (s > 60) {
                passing++;
            }
        }
        return passing;
    }

    /**
     * Returns the average of all recorded scores, rounded down to an int.
     *
     * @return the integer average, or 0 if no scores have been recorded
     */
    public int average() {
        if (scores.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return sum / count();
    }

    /**
     * Returns a one-line summary suitable for printing, e.g.
     * "count=3 highest=90 passing=2 average=70".
     *
     * @return a formatted summary line with no leading or trailing whitespace
     */
    public String summary() {
        return "count=" + count()
                + " highest=" + highest()
                + " passing=" + passingCount()
                + " average=" + average() + " ";
    }

    /** Happy-path demo. Running this counts against your 5-run budget. */
    public static void main(String[] args) {
        Sabotaged2 book = new Sabotaged2();
        book.record(90);
        book.record(60);
        book.record(40);
        System.out.println(book.summary());
    }
}
