package stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Demo {
    static final List<Task> TASKS = SampleData.TASKS;


    public static void main(String[] args) {
        //
        List<Integer> list = SampleData.NUMBERS.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .toList();
        Set<Integer> collect = SampleData.NUMBERS.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toSet());
        LinkedList<Integer> collect1 = SampleData.NUMBERS.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toCollection(LinkedList::new));
        System.out.println(collect1);
        System.out.println(collect1.getFirst());

        System.out.println(list);
        System.out.println(collect);
        collectTitles();
        groupTasks();
        partitionTasks();
        optionalResults();
        parallelStreams();
    }

    static void collectTitles() {
        String collect = TASKS.stream()
                .map(Task::title)
                .collect(Collectors.joining());
        System.out.println("Task: " + collect);
        String collect1 = TASKS.stream()
                .map(Task::title)
                .collect(Collectors.joining(","));
        System.out.println("Task: " + collect1);
        String collect2 = TASKS.stream()
                .map(Task::title)
                .collect(Collectors.joining(",", "{", "}"));
        System.out.println("Task: " + collect2);

    }

    static void groupTasks() {
        Map<Integer, Long> collect = TASKS.stream()
                .collect(Collectors.groupingBy(Task::priority,
                        Collectors.counting()));
        collect.forEach((k, v) -> System.out.println(k + " : " + v));

        TASKS.stream()
                .collect(Collectors.groupingBy(Task::priority,
                        Collectors.mapping(Task::title, Collectors.counting())))
                .forEach((k, v) -> System.out.println(k + " : " + v));

    }

    static void partitionTasks() {
        Map<Boolean, Set<Task>> collect = TASKS.stream()
                .collect(Collectors.partitioningBy(Task::done, Collectors.toSet()));
        collect.forEach((k, v) -> System.out.println(k + " : " + v));
    }

   // static Optional<Task> firstPending(int priority) {}

    static void optionalResults() {
        Optional<Task> first = TASKS.stream()
                .filter(t -> t.priority() == 1)
                .findFirst();
        first.ifPresent(t -> System.out.println("Task: " + t));

        Optional<Object> empty = Optional.empty();
        if(empty.isEmpty()) {
            System.out.println("No task found");
        }
        Optional<Task> fallback = Optional.of(new Task("Fallback TEst", 1, false));

        if(fallback.isPresent()) {
            System.out.println("Task: " + fallback.orElseGet(() -> new Task("Fallback", 1, false)));
        }
        Task task = TASKS.stream()
                .filter(t -> t.priority() == 10)
                .findAny()
                .orElseGet(() -> new Task("Fallback", 1, false));
        System.out.println("Task: " + task);

        Task task1 = TASKS.stream()
                .filter(t -> t.priority() == 2)
                .findAny()
                .orElseThrow();
        System.out.println("Task: " + task1);


    }

    //static String fallbackTitle(int priority) {}

    static void parallelStreams() {

//        IntStream.rangeClosed(1, 10_000)
//                .parallel()
//                .mapToLong(n -> (long) n * n)
//                .forEach(System.out::println);
    }
}
