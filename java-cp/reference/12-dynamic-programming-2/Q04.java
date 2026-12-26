import java.io.*;
import java.util.*;

public class Q04 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[][] cost = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                st.nextToken();
                cost[i][j] = (int) st.nval;
            }
        }

        final long INF = Long.MAX_VALUE / 2;
        int fullMask = 1 << n;
        long[] dp = new long[fullMask];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] >= INF) continue;
            int worker = Integer.bitCount(mask);
            if (worker == n) continue;
            for (int task = 0; task < n; task++) {
                if ((mask & (1 << task)) != 0) continue;
                int nextMask = mask | (1 << task);
                long cand = dp[mask] + cost[worker][task];
                if (cand < dp[nextMask]) {
                    dp[nextMask] = cand;
                }
            }
        }
        System.out.println(dp[fullMask - 1]);
    }
}
