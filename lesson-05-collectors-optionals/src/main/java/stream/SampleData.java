package stream;
import java.util.List;
public final class SampleData {
    private SampleData() {}
    public static final List<Task> TASKS = List.of(
        new Task("Write report", 2, false),
        new Task("Fix login bug", 3, false),
        new Task("Buy groceries", 1, false),
        new Task("Plan sprint", 2, false),
        new Task("Send email", 1, true),
        new Task("Review PR", 3, true));
    public static final List<Transaction> TRANSACTIONS = List.of(
        new Transaction("T1", 50), new Transaction("T2", 150),
        new Transaction("T3", 100), new Transaction("T4", 220));
    public static final List<Integer> NUMBERS = List.of(3, 1, 3, 2, 5, 2);
    public static final List<String> WORDS = List.of("java", "stream", "java", "api");
}
