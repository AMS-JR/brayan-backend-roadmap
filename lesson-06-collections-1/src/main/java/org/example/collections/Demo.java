package org.example.collections;

import org.example.collections.SampleData;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
//        testCollections();
        readDeclaration();
        testArrayList();
        testHashSet();
        testHashMap();
    }

    private static void testHashMap() {
        Map<String, String> products = new HashMap<>(SampleData.PRODUCTS);
        System.out.println(products);
        products.put("J12", "Coffee");
        System.out.println(products);
        products.put("R07", "Rice");
        System.out.println(products);
        products.put("S08", "Sugar");
        System.out.println(products.get("R07"));
        products.forEach((k, v) -> System.out.println(k + " : " + v));
        products.replace("K07", "Brown Rice");
        System.out.println(products);
        HashMap<Integer, Task> tasks = new HashMap<>();
        tasks.put(101, new Task(101, "Fix login"));
        tasks.put(102, new Task(102, "Fix login"));
        tasks.put(103, new Task(103, "Review PR"));
        System.out.println(tasks);
        for (Task task : tasks.values()) {
            if (task.id() == 102) {
                System.out.println(task);
            }
        }

    }

    private static void testHashSet() {
        Set<Integer> integers = new HashSet<>(SampleData.VISITS);
        System.out.println(integers);
        integers.add(103);
        System.out.println(integers);
        integers.remove(101);
        System.out.println(integers);
        System.out.println(integers.size());
        System.out.println(integers.contains(103));
        Set<Task> tasks = new HashSet<>(SampleData.TASKS);
        System.out.println(tasks);
        tasks.add(new Task(102, "Fix login"));
        System.out.println(tasks);


    }

    private static void testArrayList() {
        List<Integer> lists = new ArrayList<>(SampleData.VISITS);
        System.out.println(lists);
        lists.add(103);
        System.out.println(lists);
        lists.add(2, 104);
        System.out.println(lists);
        System.out.println(lists.get(2));
        System.out.println(lists.indexOf(101));
        lists.set(2, 105);
        System.out.println(lists);
        lists.sort(Comparator.naturalOrder());
        System.out.println(lists);
        ArrayList<Task> tasks = new ArrayList<>(SampleData.TASKS);
        tasks.sort(Comparator.comparing(Task::id));
        System.out.println(tasks);
        Collections.sort(tasks, Comparator.comparing(Task::id));
        System.out.println(tasks);


    }

    private static void readDeclaration() {

    }

    private static void testCollections() {
        Collection<Integer> visits = new ArrayList<>(List.of(101, 102, 101));
        System.out.println(visits);
        visits.add(103);
        System.out.println(visits);
        System.out.println(visits.contains(101));
        Iterator<Integer> iterator = visits.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        visits.clear();
        System.out.println(visits);

    }
}
