package com.kilches.javastreamsadvanced.JavaWithMeennuJaiswal;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * This is problem statement and solution are from JavaWithMeennuJaiswal Youtube channel
 * https://www.youtube.com/watch?v=ZEaumD5ZNqU
 */
public class Solution {

    public static void main(String[] args) {

        Trader raoul = new Trader("Raoule", "Cambridge");
        Trader mario = new Trader("Mario", "Milan");
        Trader alan = new Trader("Alan", "Cambridge");
        Trader brian = new Trader("Brian", "Cambridge");

        List<Transaction> transactions = Arrays.asList(new Transaction(raoul, 2012, 1000),
                new Transaction(mario, 2012, 710),
                new Transaction(alan, 2012, 950),
                new Transaction(brian, 2011, 300),
                new Transaction(raoul, 2011, 400),
                new Transaction(mario, 2012, 700)
        );

        //1. find all transactions in year 2011 and sort them by value (small to high)
        List<Transaction> transactionsIn20011Sorted = transactions.stream().
                filter(t -> t.getYear() == 2011).
                sorted(Comparator.comparingInt(Transaction::getValue).reversed()).
                collect(Collectors.toList());
        System.out.println("transactions in year 2011 and sort them by value (small to high)");
        transactionsIn20011Sorted.forEach(System.out::println);
        System.out.println("                       ");

        //2. what are the unique cities where traders work
        List<String> uniqueCities = transactions.stream().
                map(transaction -> transaction.getTrader().getCity())
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Distinct Cities are ");
        uniqueCities.forEach(System.out::println);
        System.out.println("                       ");

        //3. find all the traders from Cambridge and sort them by name
        List<Trader> tradersList = transactions.stream()
                .map(transaction -> transaction.getTrader())
                .filter(trader -> trader.getCity().equals("Cambridge"))
                .distinct()
                .sorted(Comparator.comparing(Trader::getName))
                .collect(Collectors.toList());
        System.out.println("traders from Cambridge and sort by name");
        tradersList.forEach(System.out::println);
        System.out.println("                       ");

        //4. Return a String of trader's names sorted alphabetically
        String  tradersNamesSorted= transactions.stream()
                .map(transaction -> transaction.getTrader().getName())
                .distinct()
                .sorted()
                .reduce("", (s1, s2) -> s1 + s2);
        System.out.println("Trader's names sorted alphabetically " + tradersNamesSorted);
        System.out.println("                       ");

        //5.Are any traders based in Milan
        List<Trader> tradersInMilan = transactions.stream()
                .map(transaction -> transaction.getTrader())
                .filter(trader -> trader.getCity().equals("Milan"))
                .collect(Collectors.toList());
        //Alternative approach - you can also use following
        //boolean inMilan = transactions.stream().anyMatch(transaction -> transaction.getTrader().getCity().equals("Milan"));
        System.out.println("traders based in Milan ");
        tradersInMilan.forEach(System.out::println);
        System.out.println("                       ");

        //6.Print all transaction values from the traders living in Cambridge
        System.out.println("transaction values from the traders living in Cambridge");
        transactions.stream()
                .filter(transaction -> transaction.getTrader().getCity().equals("Cambridge"))
                .map(transaction -> transaction.getValue())
                        .forEach(System.out::println);
        System.out.println("                       ");

        //7.what's the highest value of all the transactions i.e. Transaction with the highest value
        Transaction maxTransaction = transactions.stream().max(Comparator.comparingInt(Transaction::getValue)).get();
        //Alternative approach - you can also use following
/*        Optional<Integer> hightestTranOpt = transactions.stream()
                .map(Transaction::getValue)
                        .reduce(Integer::max);
        hightestTranOpt.ifPresent(System.out::println);*/
        System.out.println("Transaction with the highest value = " + maxTransaction);
        System.out.println("                       ");

        //8. find the transaction with the smallest value
        Optional<Integer> lowestTransaction = transactions.stream()
                .map(transaction -> transaction.getValue())
                .reduce(Integer::min);
        System.out.println("Transaction with the lowest value = ");
        lowestTransaction.ifPresent(System.out::println);
        System.out.println("                       ");

    }

}
