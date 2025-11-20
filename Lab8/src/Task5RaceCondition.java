import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Task5RaceCondition {

    private static int counter = 0;

    private static void runWithoutSync() throws InterruptedException {
        counter = 0;
        List<Thread> threads = new ArrayList<>();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter++;
            }
        };

        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(task);
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Without sync counter = " + counter + " (expected 5000)");
    }

    private static void runWithSync() throws InterruptedException {
        counter = 0;
        List<Thread> threads = new ArrayList<>();

        Object lock = new Object();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (lock) {
                    counter++;
                }
            }
        };

        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(task);
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("With sync counter = " + counter + " (expected 5000)");
    }

    private static void runWithAtomic() throws InterruptedException {
        AtomicInteger atomicCounter = new AtomicInteger(0);
        List<Thread> threads = new ArrayList<>();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                atomicCounter.incrementAndGet();
            }
        };

        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(task);
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("With AtomicInteger counter = " + atomicCounter.get() + " (expected 5000)");
    }

    public static void main(String[] args) throws InterruptedException {
        runWithoutSync();
        runWithSync();
        runWithAtomic();
    }
}
