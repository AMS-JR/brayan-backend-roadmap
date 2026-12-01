package org.example.method_ref;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Demo {
    record Person(String name, int age) {}
    public static void main(String[] args) {
        Function<String, Integer> toInt  = (s) -> Integer.parseInt(s);
        System.out.println(toInt.apply("1"));

        Function<String, Integer> toInt2  = Integer::parseInt;
        System.out.println(toInt2.apply("1"));

        Stream.of("1")
                .map(Integer::parseInt)
                .forEach(System.out::println);

        Function<Integer, Double> Squared = s -> Math.sqrt(s);
        Person person = new Person("Alice", 30);

        Function<Person, Integer> personAge = Person::age;
        System.out.println(personAge.apply(person));

        Supplier<List<String>> listOfStrings = ArrayList::new;

        int min = 2;
        Predicate<Task> ok = task -> task.priority() > min;
        System.out.println(ok.test(new Task("Task 1", 5)));
    }
}
