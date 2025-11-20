import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
        Random random = new Random();
        final boolean[] running = { true };

        Thread producer = new Thread(() -> {
            while (running[0]) {
                try {
                    int value = random.nextInt(100);
                    queue.put(value);
                    System.out.println("Produced: " + value);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    break;
                }
            }
            System.out.println("Producer stopped.");
        });

        Thread consumer = new Thread(() -> {
            while (running[0] || !queue.isEmpty()) {
                try {
                    Integer value = queue.take();
                    System.out.println("Consumed: " + value);
                } catch (InterruptedException e) {
                    break;
                }
            }
            System.out.println("Consumer stopped.");
        });

        producer.start();
        consumer.start();

        Thread.sleep(10_000);
        running[0] = false;
        producer.interrupt();
        consumer.interrupt();

        producer.join();
        consumer.join();

        System.out.println("Finished 10 seconds.");
    }
}
