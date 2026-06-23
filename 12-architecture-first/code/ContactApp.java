// ContactApp.java — the "one-class monster" from Chapter 12, Rep 2 (exercises.md).
// Provided as-is for the Rep 2 critique and the Rep 3 split: this single class
// does UI, persistence, AND domain logic, and Contact exposes public fields.
// Those are the DELIBERATE architectural smells you are asked to find and fix —
// do not treat this as a model to imitate. It compiles and runs; that is the trap.

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContactApp {

    // State lives right here in the "app" class — one of the smells.
    private final List<Contact> contacts = new ArrayList<>();
    private Path saveFile = Path.of("contacts.txt"); // hard-coded persistence detail
    private final Scanner stdin = new Scanner(System.in);

    // The whole program in one method: menu loop, parsing, dispatch, output.
    public void run() {
        load();
        printMenu();
        boolean running = true;
        while (running) {
            System.out.print("> ");
            if (!stdin.hasNextLine()) {
                break;
            }
            String line = stdin.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+");
            String cmd = parts[0].toLowerCase();
            switch (cmd) {
                case "add":
                    if (parts.length >= 3) {
                        addContact(parts[1], parts[2]);
                        System.out.println("added " + parts[1]);
                    } else {
                        System.out.println("usage: add <name> <phone>");
                    }
                    break;
                case "delete":
                    if (parts.length >= 2) {
                        deleteContact(parts[1]);
                        System.out.println("deleted " + parts[1]);
                    } else {
                        System.out.println("usage: delete <name>");
                    }
                    break;
                case "find":
                    if (parts.length >= 2) {
                        Contact c = findContact(parts[1]);
                        System.out.println(c == null ? "not found" : formatContact(c));
                    } else {
                        System.out.println("usage: find <name>");
                    }
                    break;
                case "list":
                    for (Contact c : allContacts()) {
                        System.out.println(formatContact(c));
                    }
                    break;
                case "save":
                    save();
                    System.out.println("saved");
                    break;
                case "menu":
                    printMenu();
                    break;
                case "quit":
                    save();
                    running = false;
                    break;
                default:
                    System.out.println("unknown command: " + cmd);
            }
        }
    }

    public void addContact(String name, String phone) {
        Contact existing = findContact(name);
        if (existing != null) {
            existing.phone = phone; // reaching into a public field — another smell
            return;
        }
        Contact c = new Contact();
        c.name = name;
        c.phone = phone;
        contacts.add(c);
    }

    public void deleteContact(String name) {
        Contact c = findContact(name);
        if (c != null) {
            contacts.remove(c);
        }
    }

    public Contact findContact(String name) {
        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public List<Contact> allContacts() {
        return contacts; // leaks the internal list — yet another smell
    }

    // Persistence baked into the same class that does the UI and the domain.
    public void save() {
        List<String> lines = new ArrayList<>();
        for (Contact c : contacts) {
            lines.add(c.name + "\t" + c.phone);
        }
        try {
            Files.write(saveFile, lines);
        } catch (IOException e) {
            System.out.println("could not save: " + e.getMessage());
        }
    }

    public void load() {
        if (!Files.exists(saveFile)) {
            return;
        }
        try {
            for (String line : Files.readAllLines(saveFile)) {
                String[] f = line.split("\t");
                if (f.length == 2) {
                    Contact c = new Contact();
                    c.name = f[0];
                    c.phone = f[1];
                    contacts.add(c);
                }
            }
        } catch (IOException e) {
            System.out.println("could not load: " + e.getMessage());
        }
    }

    public void printMenu() {
        System.out.println("Contacts — commands:");
        System.out.println("  add <name> <phone>");
        System.out.println("  delete <name>");
        System.out.println("  find <name>");
        System.out.println("  list");
        System.out.println("  save");
        System.out.println("  quit");
    }

    public String formatContact(Contact c) {
        return c.name + " : " + c.phone;
    }

    public void parseCommandLine(String[] args) {
        // Even argument parsing lives in this class. If a path is supplied, use it.
        if (args.length >= 1) {
            saveFile = Path.of(args[0]);
        }
    }

    public static void main(String[] args) {
        ContactApp app = new ContactApp();
        app.parseCommandLine(args);
        app.run();
    }
}

// Public mutable fields — no encapsulation. Part of the deliberate problem set.
class Contact {
    public String name;
    public String phone;
}
