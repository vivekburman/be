import java.io.*;
import java.util.*;

public class Q06 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            coins[i] = (int) st.nval;
        }
        st.nextToken();
        int amount = (int) st.nval;

        final int INF = Integer.MAX_VALUE / 2;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int x = 1; x <= amount; x++) {
            for (int c : coins) {
                if (c <= x && dp[x - c] + 1 < dp[x]) {
                    dp[x] = dp[x - c] + 1;
                }
            }
        }
        System.out.println(dp[amount] >= INF ? -1 : dp[amount]);
    }
}
