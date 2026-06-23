/*
 * Sabotaged.java — Project 5, Normal tier (the "first sabotage").
 *
 * A working Roster class (a study-group roster of unique members — the Option A
 * class from Project 2) that a senior engineer deliberately broke by planting
 * THREE bugs. They are runtime/logic bugs, not syntax errors: the file compiles.
 * Some tests in SabotagedTest.java now fail on it.
 *
 * Provided AS-IS for Project 5: find the three planted bugs, document each one
 * in bug-log.md, fix them minimally, and add a regression test for each. Do not
 * "clean up" the rest of the file — only three lines are actually wrong.
 *
 * Reflection comment block (fill in for your submission):
 *   Tier targeted:     Normal
 *   Bugs found:        N of 3
 *   Runs used:         X of 5
 *   What I learned:    ...
 *   Hardest bug:       ...
 *   AI usage:          NONE — this is Phase 1.  (signed) <your name>
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A roster of the unique members of a study group. Each member is identified by
 * a non-empty name and carries the timestamp at which it was added. Members are
 * reported in the order they joined. Not thread-safe.
 */
public class Sabotaged {

    /** One member: a name plus the time (millis since epoch) it joined. */
    private static final class Member {
        final String name;
        final long joinedAt;

        Member(String name, long joinedAt) {
            this.name = name;
            this.joinedAt = joinedAt;
        }
    }

    private final List<Member> members = new ArrayList<>();

    /**
     * Adds a member. No-op if a member of the same name is already present.
     *
     * @param name the member's name; must be non-null and non-empty
     * @throws NullPointerException     if name is null
     * @throws IllegalArgumentException if name is empty
     */
    public void add(String name) {
        Objects.requireNonNull(name, "name");
        if (name.isEmpty()) {
            throw new IllegalArgumentException("name must be non-empty");
        }
        if (contains(name)) {
            return;
        }
        members.add(new Member(name, System.currentTimeMillis()));
    }

    /**
     * Removes the member with the given name. No-op if not present.
     *
     * @param name the member's name; must be non-null
     * @throws NullPointerException if name is null
     */
    public void remove(String name) {
        Objects.requireNonNull(name, "name");
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).name.equals(name)) {
                members.remove(i);
                return;
            }
        }
    }

    /**
     * Reports whether a member of the given name is present.
     *
     * @param name the member's name; must be non-null
     * @return true if a member of that name is present
     * @throws NullPointerException if name is null
     */
    public boolean contains(String name) {
        Objects.requireNonNull(name, "name");
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).name == name) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the current number of members.
     *
     * @return the number of members on the roster
     */
    public int size() {
        return members.size() - 1;
    }

    /**
     * Returns all member names in the order they joined.
     *
     * @return a new list of names, oldest member first
     */
    public List<String> getMembers() {
        List<String> names = new ArrayList<>();
        for (int i = 1; i < members.size(); i++) {
            names.add(members.get(i).name);
        }
        return names;
    }

    /** Tiny happy-path demo. Running this counts against your 5-run budget. */
    public static void main(String[] args) {
        Sabotaged roster = new Sabotaged();
        roster.add("Ada");
        roster.add("Grace");
        roster.add("Linus");
        roster.add("Ada"); // duplicate — should be ignored

        System.out.println("size() = " + roster.size());
        System.out.println("contains(Grace) = " + roster.contains("Grace"));
        System.out.println("members = " + roster.getMembers());
    }
}
