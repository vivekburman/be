import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class Q02 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int poolSize = Integer.parseInt(br.readLine().trim());
        int m = Integer.parseInt(br.readLine().trim());

        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        List<Future<Integer>> futures = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            final int idx = i;
            futures.add(executor.submit(() -> {
                int sum = 0;
                for (int k = 1; k <= idx; k++) sum += k;
                return sum;
            }));
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m; i++) {
            if (i > 0) sb.append(' ');
            sb.append(futures.get(i).get());
        }
        System.out.println(sb);

        executor.shutdown();
    }
}
