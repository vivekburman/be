import java.io.*;
import java.util.concurrent.locks.*;

public class Q04 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine().trim());
        String[] balStr = br.readLine().trim().split("\\s+");
        int[] balances = new int[k];
        for (int i = 0; i < k; i++) balances[i] = Integer.parseInt(balStr[i]);

        ReentrantLock[] locks = new ReentrantLock[k];
        for (int i = 0; i < k; i++) locks[i] = new ReentrantLock();

        int t = Integer.parseInt(br.readLine().trim());
        Thread[] threads = new Thread[t];
        for (int i = 0; i < t; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            final int from = Integer.parseInt(parts[0]);
            final int to = Integer.parseInt(parts[1]);
            final int amount = Integer.parseInt(parts[2]);
            threads[i] = new Thread(() -> {
                int first = Math.min(from, to);
                int second = Math.max(from, to);
                locks[first].lock();
                try {
                    locks[second].lock();
                    try {
                        balances[from] -= amount;
                        balances[to] += amount;
                    } finally {
                        locks[second].unlock();
                    }
                } finally {
                    locks[first].unlock();
                }
            });
        }
        for (Thread th : threads) th.start();
        for (Thread th : threads) th.join();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < k; i++) {
            if (i > 0) sb.append(' ');
            sb.append(balances[i]);
        }
        System.out.println(sb);
    }
}
