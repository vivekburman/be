import java.io.*;
import java.lang.reflect.Array;
import java.util.Arrays;

public class Q01 {
    public static void main(String[] args) throws IOException {
        // your code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] arr = Arrays.stream(br.readLine().trim().split(" ")).mapToInt(Integer::parseInt).toArray();
        int[] prefixSum = new int[n + 1];
        prefixSum[0] = 0;
        for(int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + arr[i];
        }
        int q = Integer.parseInt(br.readLine().trim());
        while (q > 0) {
            int[] lr = Arrays.stream(br.readLine().trim().split(" ")).mapToInt(Integer::parseInt).toArray();
            System.out.println(prefixSum[lr[1]] - prefixSum[lr[0] - 1]);
            q--;
        }
    }
}
