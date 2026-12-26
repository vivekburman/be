import java.io.*;
import java.util.concurrent.*;

public class Q07 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] parts = br.readLine().trim().split("\\s+");
        int a = Integer.parseInt(parts[0]);
        int b = Integer.parseInt(parts[1]);
        int c = Integer.parseInt(parts[2]);
        int d = Integer.parseInt(parts[3]);

        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> a + b);
        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> c + d);

        CompletableFuture<Integer> combined = future1.thenCombine(future2, (x, y) -> x * y);
        CompletableFuture<Integer> finalResult = combined.thenApply(x -> x + 1);

        System.out.println(finalResult.get());
    }
}
