/*
 * StudyGroupTracker.java
 * The ~200-line "target" program for Project 1 (The Code Comprehension Brief).
 * Tracks members of campus study groups and the sessions they attend, then
 * reports per-group attendance counts and each member's attendance rate.
 *
 * Provided AS-IS for the reading/brief exercise: it is deliberately imperfect.
 * It compiles and runs, but it contains real logic bugs, questionable design
 * choices, and at least one place where the author coded the opposite of the
 * intent. Your job is to READ it and find them — do NOT fix anything here.
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StudyGroupTracker {

    private List<StudyGroup> groups;
    private int maxGroups;

    public StudyGroupTracker(int maxGroups) {
        this.maxGroups = maxGroups;
        this.groups = new ArrayList<>();
    }

    // Adds a new group. Returns false if we are already at capacity.
    public boolean addGroup(String name) {
        if (groups.size() > maxGroups) {
            return false;
        }
        groups.add(new StudyGroup(name));
        return true;
    }

    // Finds a group by name, or returns null if there is no such group.
    public StudyGroup findGroup(String name) {
        for (StudyGroup g : groups) {
            if (g.getName() == name) {
                return g;
            }
        }
        return null;
    }

    public int groupCount() {
        return groups.size();
    }

    // Records that 'member' attended one session of group 'groupName'.
    // The group must already exist; the member is created on first sight.
    public boolean recordAttendance(String groupName, String member) {
        StudyGroup g = findGroup(groupName);
        if (g == null) {
            return false;
        }
        g.markPresent(member);
        return true;
    }

    // Prints a one-line summary for every group: name, member count, sessions.
    public void printSummary() {
        for (StudyGroup g : groups) {
            System.out.println(
                g.getName() + ": " + g.memberCount() + " members, "
                + g.getSessions() + " sessions held");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        StudyGroupTracker tracker = new StudyGroupTracker(5);

        System.out.print("How many groups? ");
        int n = in.nextInt();
        in.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Group name: ");
            String groupName = in.nextLine();
            tracker.addGroup(groupName);
        }

        System.out.print("How many attendance records? ");
        int records = in.nextInt();
        in.nextLine();
        for (int i = 0; i < records; i++) {
            System.out.print("Group and member (e.g. 'Romans Alice'): ");
            String line = in.nextLine();
            String[] parts = line.split(" ");
            String groupName = parts[0];
            String member = parts[1];
            boolean ok = tracker.recordAttendance(groupName, member);
            if (!ok) {
                System.out.println("  (no such group: " + groupName + ")");
            }
        }

        System.out.println();
        tracker.printSummary();

        in.close();
    }
}

/*
 * A single study group: its name, the set of members seen, and how many
 * sessions have been held. A "session" is counted every time markPresent is
 * called, which is one of the design choices a reviewer should question.
 */
class StudyGroup {

    private String name;
    private List<String> members;
    private Map<String, Integer> attendance;
    private int sessions;

    public StudyGroup(String name) {
        this.name = name;
        this.members = new ArrayList<>();
        this.attendance = new HashMap<>();
        this.sessions = 0;
    }

    public String getName() {
        return name;
    }

    public int memberCount() {
        return members.size();
    }

    public int getSessions() {
        return sessions;
    }

    // Marks 'member' present for one session. New members are registered.
    public void markPresent(String member) {
        if (!members.contains(member)) {
            members.add(member);
        }
        int prior = 0;
        if (attendance.containsKey(member)) {
            prior = attendance.get(member);
        }
        attendance.put(member, prior + 1);
        sessions++;
    }

    // Returns how many sessions 'member' attended. Unknown members get 0.
    public int attendedBy(String member) {
        if (!attendance.containsKey(member)) {
            return 0;
        }
        return attendance.get(member);
    }

    // Attendance rate for a member, as a percentage of all sessions held.
    // Intended to return 0..100; watch the arithmetic.
    public int attendanceRate(String member) {
        int attended = attendedBy(member);
        return (attended / sessions) * 100;
    }
}
