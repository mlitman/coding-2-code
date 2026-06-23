package app.model;

// Member.java — a leaf .java file two directories deep (app/model/).
// Part of the sample_tree fixture for Project 7, Problem 2.
public class Member {
    private final String name;
    private final String email;

    public Member(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
