package com.kilches.java8features.completablefuture;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class WhyNotFuture {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(10);

        Future<List<Integer>> future = executorService.submit(() -> {
            //making an api call
            System.out.println("Thread: " + Thread.currentThread().getName());
            //delay(1);
            return Arrays.asList(1, 2, 3);
        });
        List<Integer> integers = future.get();
        System.out.println(integers);


    }

    private static void delay(int min) {

        try {
            TimeUnit.MINUTES.sleep(min);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
