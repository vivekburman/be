import java.io.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class Q08 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int m = Integer.parseInt(br.readLine().trim());
        int c = Integer.parseInt(br.readLine().trim());

        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>();
        final int POISON = Integer.MIN_VALUE;
        AtomicLong total = new AtomicLong(0);
        CountDownLatch producersDone = new CountDownLatch(n);

        try (ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int p = 0; p < n; p++) {
                final int producerId = p;
                pool.submit(() -> {
                    try {
                        for (int j = 0; j < m; j++) {
                            queue.put(producerId * m + j);
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        producersDone.countDown();
                    }
                });
            }

            for (int i = 0; i < c; i++) {
                pool.submit(() -> {
                    try {
                        while (true) {
                            int item = queue.take();
                            if (item == POISON) break;
                            total.addAndGet(item);
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }

            producersDone.await();
            for (int i = 0; i < c; i++) {
                queue.put(POISON);
            }
        }

        System.out.println(total.get());
    }
}
