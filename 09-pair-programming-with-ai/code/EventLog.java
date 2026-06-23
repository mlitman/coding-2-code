/*
 * EventLog.java — the worked example from Chapter 9, §9.7.
 *
 * A chronological log of named events grouped by category. This is the
 * AI-generated implementation AFTER the senior's one review fix:
 * categories() returns Set.copyOf(...) so callers cannot mutate internal state.
 * Use this as the starting point for Project 9 (Spec -> AI -> Review).
 */

import java.time.Instant;
import java.util.*;

public class EventLog {
    public record Event(String category, String description, Instant timestamp) {}

    private final Map<String, List<Event>> events = new HashMap<>();

    public void log(String category, String description) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("category must be non-blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must be non-blank");
        }
        Event e = new Event(category, description, Instant.now());
        events.computeIfAbsent(category, k -> new ArrayList<>()).add(e);
    }

    public List<Event> recent(String category, int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        List<Event> all = events.getOrDefault(category, List.of());
        int from = Math.max(0, all.size() - n);
        List<Event> tail = new ArrayList<>(all.subList(from, all.size()));
        Collections.reverse(tail);
        return tail;
    }

    public Set<String> categories() {
        return Set.copyOf(events.keySet());
    }

    // A tiny demo so the class is runnable on its own. Project 9 replaces
    // this with the EventLogTest.java JUnit suite.
    public static void main(String[] args) {
        EventLog log = new EventLog();
        log.log("auth", "login");
        log.log("auth", "logout");
        log.log("db", "connect");
        System.out.println("categories = " + new TreeSet<>(log.categories()));
        System.out.println("recent auth (2) = " + log.recent("auth", 2));
        System.out.println("recent missing (5) = " + log.recent("missing", 5));
    }
}
