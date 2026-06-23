package app.model;

import java.util.ArrayList;
import java.util.List;

// Ministry.java — a second leaf .java file in app/model/, so the walker has
// to return more than one file from the same directory.
public class Ministry {
    private final String name;
    private final List<Member> members = new ArrayList<>();

    public Ministry(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void add(Member m) {
        members.add(m);
    }

    public int size() {
        return members.size();
    }
}
