/* 
NEW - Thread object created

RUNNABLE - Ready or executing

BLOCKED - Waiting for a monitor lock


WAITING -Waiting indefinitely for another thread


TIMED_WAITING - Waiting for a specified duration


TERMINATED - Execution completed
*/

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Counter {
    int count = 0;

    synchronized void increment() {
        count++;
    }
}

class MyThread extends Thread{
    public void run(){
        System.out.println("Thread is running");
    }
}
public class Concurrency {
    public static void main(String[] args){
        MyThread t1 = new MyThread();
        t1.start();

        // Lambda expression for Thread
        Thread t = new Thread(() -> {
        System.out.println("Running");
    });

    t.start();

    // ExecutorService
    ExecutorService executor = Executors.newFixedThreadPool(3);

    for (int i = 1; i <= 5; i++) {
        int taskId = i;

        executor.submit(() -> {
            System.out.println(
                "Executing task " + taskId
            );
        });
    }

    executor.shutdown();
    }
}

/*
Concept	Meaning
synchronized	Mutual exclusion using monitor locks
volatile	Provides visibility guarantees for shared variables
AtomicInteger	Thread-safe atomic integer operations
ExecutorService	Manages thread pools
Callable	Task that returns a result
Future	Represents a pending or completed result
CompletableFuture	Supports asynchronous computation
Deadlock	Threads wait indefinitely for each other's locks
 */
