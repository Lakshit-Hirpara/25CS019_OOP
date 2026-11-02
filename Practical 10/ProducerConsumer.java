import java.util.ArrayDeque;
import java.util.Queue;

public class ProducerConsumer {
    private static final int CAPACITY = 3;
    private static final int ITEM_COUNT = 10;

    private final Queue<Integer> buffer = new ArrayDeque<>();

    private synchronized void put(int item) throws InterruptedException {
        while (buffer.size() == CAPACITY) {
            wait();
        }
        buffer.add(item);
        System.out.println("Produced: " + item);
        notifyAll();
    }

    private synchronized int take() throws InterruptedException {
        while (buffer.isEmpty()) {
            wait();
        }
        int item = buffer.remove();
        System.out.println("Consumed: " + item);
        notifyAll();
        return item;
    }

    public static void main(String[] args) throws InterruptedException {
        ProducerConsumer demo = new ProducerConsumer();
        Thread producer = new Thread(() -> {
            for (int item = 1; item <= ITEM_COUNT; item++) {
                try {
                    demo.put(item);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        Thread consumer = new Thread(() -> {
            for (int item = 1; item <= ITEM_COUNT; item++) {
                try {
                    demo.take();
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("Completed " + ITEM_COUNT + " items.");
    }
}