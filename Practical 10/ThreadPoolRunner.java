import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadPoolRunner {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (int taskId = 1; taskId <= 10; taskId++) {
            int id = taskId;
            executor.submit(() -> {
                System.out.println("Task " + id + " on " + Thread.currentThread().getName());
                try {
                    TimeUnit.MILLISECONDS.sleep(50);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        executor.shutdown();
        if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
            executor.shutdownNow();
        }
    }
}