import java.io.*;
import java.util.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                st.nextToken();
                dist[i][j] = (int) st.nval;
            }
        }

        final int INF = Integer.MAX_VALUE / 2;
        int fullMask = 1 << n;
        long[][] dp = new long[fullMask][n];
        for (long[] row : dp) Arrays.fill(row, INF);
        dp[1][0] = 0;

        for (int mask = 1; mask < fullMask; mask++) {
            if ((mask & 1) == 0) continue;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 || dp[mask][i] >= INF) continue;
                for (int j = 0; j < n; j++) {
                    if ((mask & (1 << j)) != 0) continue;
                    int nextMask = mask | (1 << j);
                    long cand = dp[mask][i] + dist[i][j];
                    if (cand < dp[nextMask][j]) {
                        dp[nextMask][j] = cand;
                    }
                }
            }
        }

        long best = INF;
        int full = fullMask - 1;
        for (int i = 1; i < n; i++) {
            if (dp[full][i] < INF) {
                best = Math.min(best, dp[full][i] + dist[i][0]);
            }
        }
        if (n == 1) best = 0;
        System.out.println(best);
    }
}
