/*
 * EventLogTest.java — the JUnit 5 test suite from Chapter 9, §9.7.
 *
 * Eight tests exercising EventLog's happy paths, error cases, edge cases,
 * and the "internal state is not exposed" invariant. Requires JUnit 5 on the
 * classpath (OnlineGDB provides it; locally see Appendix B). The last test is
 * the one that would have caught the "live view" bug if review had missed it.
 */

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Set;

public class EventLogTest {

    @Test
    void newLogHasNoCategories() {
        EventLog log = new EventLog();
        assertTrue(log.categories().isEmpty());
    }

    @Test
    void recentOnUnknownCategoryReturnsEmpty() {
        EventLog log = new EventLog();
        assertEquals(List.of(), log.recent("missing", 5));
    }

    @Test
    void logRecordsAndRecentReturnsNewestFirst() {
        EventLog log = new EventLog();
        log.log("auth", "login");
        log.log("auth", "logout");
        List<EventLog.Event> events = log.recent("auth", 5);
        assertEquals(2, events.size());
        assertEquals("logout", events.get(0).description());
        assertEquals("login",  events.get(1).description());
    }

    @Test
    void recentRespectsLimit() {
        EventLog log = new EventLog();
        for (int i = 0; i < 5; i++) log.log("x", "e" + i);
        assertEquals(2, log.recent("x", 2).size());
    }

    @Test
    void recentZeroReturnsEmpty() {
        EventLog log = new EventLog();
        log.log("x", "e0");
        assertEquals(List.of(), log.recent("x", 0));
    }

    @Test
    void logRejectsBlankCategory() {
        EventLog log = new EventLog();
        assertThrows(IllegalArgumentException.class, () -> log.log(" ", "msg"));
    }

    @Test
    void recentRejectsNegativeN() {
        EventLog log = new EventLog();
        assertThrows(IllegalArgumentException.class, () -> log.recent("x", -1));
    }

    @Test
    void categoriesCannotBeMutated() {
        EventLog log = new EventLog();
        log.log("x", "e");
        Set<String> cats = log.categories();
        assertThrows(UnsupportedOperationException.class, () -> cats.add("y"));
    }
}
