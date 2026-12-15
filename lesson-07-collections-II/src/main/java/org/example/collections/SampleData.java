package org.example.collections;

import java.util.List;

public final class SampleData {
    public static final List<Ticket> TICKETS = List.of(
            new Ticket("A"), // Fix the login bug
            new Ticket("B"), // Add password reset
            new Ticket("C")  // Update the API documentation
    );

    // Ticket A was renamed, assigned to a developer, then closed.
    public static final List<String> EDITS = List.of("Rename", "Assign", "Close");
    public static final List<String> LABELS = List.of("urgent", "backend", "urgent", "api");

    private SampleData() {}
}
