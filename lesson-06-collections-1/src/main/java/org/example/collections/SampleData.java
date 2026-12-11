package org.example.collections;

import org.example.collections.Task;

import java.util.List;
import java.util.Map;

public final class SampleData {
    public static final List<Integer> VISITS = List.of(101, 102, 101);
    public static final List<Task> TASKS = List.of(
            new Task(101, "Fix login"), new Task(102, "Fix login"), new Task(103, "Review PR"));
    public static final List<String> SCANS = List.of("B12", "K07", "B12");
    public static final Map<String, String> PRODUCTS = Map.of("B12", "Tea", "K07", "Rice");

    private SampleData() {}
}
