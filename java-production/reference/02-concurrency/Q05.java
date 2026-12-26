import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class Q05 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int m = Integer.parseInt(br.readLine().trim());
        String[] words = br.readLine().trim().split("\\s+");

        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
        Thread[] threads = new Thread[n];
        for (int i = 0; i < n; i++) {
            final int start = i * m / n;
            final int end = (i + 1) * m / n;
            threads[i] = new Thread(() -> {
                for (int j = start; j < end; j++) {
                    counts.merge(words[j], 1, Integer::sum);
                }
            });
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();

        TreeMap<String, Integer> sorted = new TreeMap<>(counts);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            sb.append(entry.getKey()).append(' ').append(entry.getValue()).append('\n');
        }
        System.out.print(sb);
    }
}
