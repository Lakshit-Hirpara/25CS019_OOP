public class CounterRace {
    private static final int THREAD_COUNT = 8;
    private static final int INCREMENTS = 100_000;

    private static final class Counter {
        private int value;

        void increment() {
            value++;
        }

        int get() {
            return value;
        }
    }

    private static final class SafeCounter {
        private int value;

        synchronized void increment() {
            value++;
        }

        synchronized int get() {
            return value;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter unsafe = new Counter();
        SafeCounter safe = new SafeCounter();
        Thread[] threads = new Thread[THREAD_COUNT];

        for (int index = 0; index < THREAD_COUNT; index++) {
            threads[index] = new Thread(() -> {
                for (int count = 0; count < INCREMENTS; count++) {
                    unsafe.increment();
                }
            });
            threads[index].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("Expected: " + THREAD_COUNT * INCREMENTS);
        System.out.println("Unsynchronized: " + unsafe.get());

        for (int index = 0; index < THREAD_COUNT; index++) {
            threads[index] = new Thread(() -> {
                for (int count = 0; count < INCREMENTS; count++) {
                    safe.increment();
                }
            });
            threads[index].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("Synchronized: " + safe.get());
    }
}