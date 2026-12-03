package stream;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Demo {
    public static void main(String[] args) {
        var tasks = SampleData.TASKS;
        var transactions = SampleData.TRANSACTIONS;
        var numbers = SampleData.NUMBERS;
        var words = SampleData.WORDS;
        var skills = SampleData.SKILLS;
        var developers = SampleData.DEVELOPERS;
        // Live coding: stream creation, peek, single use, filter, map, flatMap,
        // sorted, distinct, limit, skip, count, toList.

        List<Task> list = tasks.stream()
                .filter(task -> !task.done())
                .toList();
        System.out.println("Tasks not done: " + list);

        /// Lazy excution
        Stream<Integer> stream = numbers.stream()
                .peek(System.out::println);
        Stream<Integer> integerStream = stream.filter(n -> n > 2);
        List<Integer> list1 = integerStream.toList();
        System.out.println("Numbers: " + list1);

        //integerStream.forEach(System.out::println); // IllegalStateException: stream has already been operated upon or closed

        // creating streams
        Stream<String> empty = Stream.empty();
        List<String> list2 = empty.toList();
        System.out.println("Empty stream: " + list2);
        // of
        Stream.of(numbers).forEach(System.out::println);
        //Arrays
        Task[] taskArray = {
                new Task("Write report", 2, false),
                new Task("Fix login bug", 3, false),
                new Task("Buy groceries", 1, false),
                new Task("Plan sprint", 2, false),
                new Task("Send email", 1, true),
                new Task("Review PR", 3, true)
        };
        Stream<Task> stream1 = Arrays.stream(taskArray);
        stream1.forEach(System.out::println);
        System.out.println("Peek: ");

        // Peek
        List<String> list3 = words.stream()
                .peek(System.out::println)
                .filter(word -> word.length() > 3)
                .peek(System.out::println)
                .map(String::toUpperCase)
                .peek(System.out::println)
                .toList();

        // map
        System.out.println("Map: ");
        List<String> list4 = tasks.stream()
                .filter(task -> !task.done())
                .map(Task::title)
                .toList();
        System.out.println("Tasks not done: " + list4);

        // flatMap
        System.out.println("FlatMap: ");
        List<String> list5 = developers.stream()
                .flatMap(developer -> developer.skills().stream())
                .distinct()
                .sorted(Comparator.comparingInt(String::length))
                .toList();
        System.out.println("Skills: " + list5);

        // limit & skip
        System.out.println("Limit & Skip: ");
        List<String> list6 = numbers.stream()
                .sorted()
                .skip(2)
                .limit(3)
                .map(String::valueOf)
                .toList();
        System.out.println("Numbers: " + list6);

        // count & toList
        System.out.println("Count & toList: ");
        List<Integer> count = numbers.stream()
                .filter(n -> n > 2)
                .toList();
        System.out.println("Count: " + count);

        // MapToInt
        System.out.println("MapToInt: ");
        double sum = transactions.stream()
                .mapToDouble(Transaction::amount)
                .sum();
        System.out.println("Sum of transactions: " + sum);

        // reduce, never use
        System.out.println("Reduce: ");
        int sum1 = numbers.stream()
                .reduce(1, Integer::sum);
        System.out.println("Sum of numbers: " + sum1);


    }
}
