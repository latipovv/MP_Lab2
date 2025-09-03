package Async;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class AsyncSum {
    // Task: calculate sum from 1 to 1 billion
    static long calculateSum() {
        long sum = 0;
        for (long i = 1; i <= 1_000_000_000L; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        System.out.println("Main thread: Starting calculation...");

        // Run the task asynchronously
        CompletableFuture<Long> future = CompletableFuture.supplyAsync(AsyncSum::calculateSum);

        System.out.println("Main thread: Waiting for result...");

        // get() blocks until the result is ready
        long result = future.get();

        System.out.println("Main thread: The calculated sum is: " + result);
    }
}
