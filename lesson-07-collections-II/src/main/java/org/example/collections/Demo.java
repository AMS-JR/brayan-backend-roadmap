package org.example.collections;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
        System.out.println(SampleData.TICKETS);

        // 2. Offer A, B, C. Peek, poll, peek. Repeat on an empty queue.
//        Queue<Ticket> line = new ArrayDeque<>();
//        for (Ticket ticket : SampleData.TICKETS) {
//            line.offer(ticket);
//        }
//        System.out.println(line.peek().id());
//        System.out.println(line.element().id());
//        System.out.println(line.poll().id());
//        line.poll();
//        line.poll();
//        line.add(new Ticket("D"));
//        System.out.println(line.peek().id());

        // 3. Insert outage U at the front and FAQ ticket D at the back.
        Deque<Ticket> waiting = new ArrayDeque<>(SampleData.TICKETS);
        waiting.addFirst(new Ticket("U"));
        waiting.offerLast(new Ticket("D"));
//        waiting.forEach(ticket -> System.out.print(ticket + " "));
        System.out.println(waiting.peekFirst());
        System.out.println(waiting.peekLast().id());
//        System.out.println(waiting.pollFirst().id());
//        System.out.println(waiting.pollLast().id());

        // 4. Push the edits to ticket A. Pop twice and peek once.
        System.out.println("\nStack DEMO -> DEQUE");
        Deque<String> undo = new ArrayDeque<>();
        for (String edit : SampleData.EDITS) {
            undo.push(edit);
        }
        System.out.println("First Undo: " + undo.pop());
        System.out.println("Second Undo: " + undo.pop());
        System.out.println("Peek: " + undo.peek());
        System.out.println("Last Undo: " + undo.pop());

        System.out.println("\nStack DEMO -> OLD IMPLEMENTATION");
        Stack<String> undo2 = new Stack<>();
        for (String edit : SampleData.EDITS) {
            undo2.push(edit);
        }
        System.out.println("First Undo: " + undo2.pop());
        System.out.println("Second Undo: " + undo2.pop());
        System.out.println("Peek Undo: " + undo2.peek());

        // 5. Repeat the FIFO demo with LinkedList.
        System.out.println("\nQueue DEMO -> LINKED LIST");
        Queue<Ticket> linked = new LinkedList<>(SampleData.TICKETS);
        System.out.println(linked.poll().id());
        System.out.println(linked.peek().id());


        // 6. Check membership, compare label orders, then add billing.
        System.out.println("\nHashSet DEMO -> LABELS");
        Set<String> strings = new HashSet<>(SampleData.LABELS);
//        System.out.println("Membership: " + strings.contains("backend"));
        System.out.println(strings);
        Set<String> strings1 = new LinkedHashSet<>(SampleData.LABELS);
        System.out.println(strings1);
        Set<Ticket> strings2 = new TreeSet<>(Comparator.comparing(Ticket::id));
        strings2.addAll(SampleData.TICKETS);
        System.out.println(strings2);
        // 7. Review U, select A, undo its latest edit and show both label orders.
    }
}
