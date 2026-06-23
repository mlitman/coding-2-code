// Verse.java — data class for the Daily Verse Rotator sample-final reference solution.
// Holds one (reference, text) pair parsed from the CSV. Immutable; value equality on
// reference (a verse's reference is its identity within a cycle).
// Reference solution for Chapter 16 §exercises — read it, then build your own, then compare.

import java.util.Objects;

public final class Verse {
    private final String reference;
    private final String text;

    public Verse(String reference, String text) {
        if (reference == null || reference.isBlank()) {
            throw new IllegalArgumentException("reference must not be blank");
        }
        if (text == null) {
            throw new IllegalArgumentException("text must not be null");
        }
        this.reference = reference.trim();
        this.text = text.trim();
    }

    public String getReference() {
        return reference;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return reference + " — " + text;
    }

    // Identity within a cycle is the reference string, so equality/hash use it alone.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Verse)) return false;
        Verse other = (Verse) o;
        return reference.equals(other.reference);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reference);
    }
}
