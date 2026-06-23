// Rep7.java
// Chapter 7, Rep 7 — recursive nested-map printer. The function shape mirrors
// the data shape: a leaf is printed, a nested map recurses with deeper indent.
// LinkedHashMap is used so iteration order is the insertion order.
// Run: java Rep7

import java.util.*;

public class Rep7 {
    @SuppressWarnings("unchecked")
    public static void printNested(Map<String, Object> map, int indent) {
        String pad = "  ".repeat(indent);
        for (Map.Entry<String, Object> e : map.entrySet()) {
            System.out.print(pad + e.getKey() + ": ");
            if (e.getValue() instanceof Map<?, ?> child) {
                System.out.println();
                printNested((Map<String, Object>) child, indent + 1);
            } else {
                System.out.println(e.getValue());
            }
        }
    }

    public static void main(String[] args) {
        Map<String, Object> config = new LinkedHashMap<>();
        config.put("name", "ChurchApp");
        config.put("version", "1.0");
        Map<String, Object> server = new LinkedHashMap<>();
        server.put("host", "localhost");
        server.put("port", 8080);
        config.put("server", server);
        Map<String, Object> db = new LinkedHashMap<>();
        Map<String, Object> primary = new LinkedHashMap<>();
        primary.put("host", "db1");
        primary.put("port", 5432);
        db.put("primary", primary);
        config.put("database", db);

        printNested(config, 0);
    }
}
