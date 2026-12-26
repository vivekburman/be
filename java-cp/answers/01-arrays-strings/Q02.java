import java.io.*;
import java.util.Arrays;

public class Q02 {
    public static void main(String[] args) throws IOException {
        // your code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] nq = Arrays.stream(br.readLine().trim().split(" ")).mapToInt(Integer::parseInt).toArray();
        int n = nq[0];
        int q = nq[1];
        int[] diff = new int[n + 1];
        while (q > 0) {
            int[] lrv = Arrays.stream(br.readLine().trim().split(" ")).mapToInt(Integer::parseInt).toArray();
            diff[lrv[0] - 1] += lrv[2];
            diff[lrv[1]] -= lrv[2];
            q--;
        }
        int[] result = new int[n];
        int running = 0;
        for(int i = 0; i <n; i++) {
            running += diff[i];
            result[i] = running;
        }
        StringBuilder sb = new StringBuilder();
        for(int x: result) {
            sb.append(x).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
