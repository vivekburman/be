import java.io.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int r = (int) st.nval;
        st.nextToken();
        int c = (int) st.nval;
        int[][] grid = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                st.nextToken();
                grid[i][j] = (int) st.nval;
            }
        }

        final long MOD = 1_000_000_007L;
        long[][] dp = new long[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 1) {
                    dp[i][j] = 0;
                } else if (i == 0 && j == 0) {
                    dp[i][j] = 1;
                } else {
                    long fromTop = (i > 0) ? dp[i - 1][j] : 0;
                    long fromLeft = (j > 0) ? dp[i][j - 1] : 0;
                    dp[i][j] = (fromTop + fromLeft) % MOD;
                }
            }
        }
        System.out.println(dp[r - 1][c - 1]);
    }
}
