import java.util.concurrent.CountDownLatch;

public class SeatBookingRace {
    private static final int SEATS = 5;
    private static final int THREADS = 10;

    private static final class UnsafeBooking {
        private int seatsLeft = SEATS;
        private final CountDownLatch checked = new CountDownLatch(THREADS);
        private final CountDownLatch release = new CountDownLatch(1);

        boolean book() throws InterruptedException {
            if (seatsLeft <= 0) {
                return false;
            }
            checked.countDown();
            release.await();
            seatsLeft--;
            return true;
        }

        void releaseAfterChecks() throws InterruptedException {
            checked.await();
            release.countDown();
        }
    }

    private static final class SafeBooking {
        private int seatsLeft = SEATS;

        synchronized boolean book() {
            if (seatsLeft == 0) {
                return false;
            }
            seatsLeft--;
            return true;
        }
    }

    private static int runUnsafe() throws InterruptedException {
        UnsafeBooking booking = new UnsafeBooking();
        int[] successes = {0};
        Thread[] threads = new Thread[THREADS];
        for (int index = 0; index < THREADS; index++) {
            threads[index] = new Thread(() -> {
                try {
                    if (booking.book()) {
                        synchronized (successes) {
                            successes[0]++;
                        }
                    }
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            });
            threads[index].start();
        }
        booking.releaseAfterChecks();
        for (Thread thread : threads) {
            thread.join();
        }
        return successes[0];
    }

    private static int runSafe() throws InterruptedException {
        SafeBooking booking = new SafeBooking();
        int[] successes = {0};
        Thread[] threads = new Thread[THREADS];
        for (int index = 0; index < THREADS; index++) {
            threads[index] = new Thread(() -> {
                if (booking.book()) {
                    synchronized (successes) {
                        successes[0]++;
                    }
                }
            });
            threads[index].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        return successes[0];
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Unsynchronized bookings: " + runUnsafe());
        System.out.println("Synchronized bookings: " + runSafe());
    }
}