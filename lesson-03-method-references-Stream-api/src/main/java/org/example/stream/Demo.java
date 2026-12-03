package org.example.stream;

import java.util.List;
import java.util.function.Predicate;

public class Demo {
    public static void main(String[] args) {
        // Transactions
        List<Transaction> transactions = List.of(
                new Transaction("paypal", 100.0),
                new Transaction("uber eats", 200.0),
                new Transaction("amazon", 300.0)
        );
        double totalAmount = 0.0;
        for (var transaction : transactions) {
            totalAmount += transaction.amount();
        }
        System.out.println("Total amount: " + totalAmount);
        Predicate<Transaction> isMoreThan100 = transaction -> transaction.amount() > 100;

        var sum = transactions
                        .stream()
                        .filter(isMoreThan100)
                        .mapToDouble(Transaction::amount)
                         .peek(System.out::println)
                        .sum();
        System.out.println("Total amount: " + sum);


    }
}
