import java.io.*;

public class Q05 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int w = (int) st.nval;
        int[] wt = new int[n], val = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            wt[i] = (int) st.nval;
            st.nextToken();
            val[i] = (int) st.nval;
        }

        long[] dp = new long[w + 1];
        for (int i = 0; i < n; i++) {
            for (int cap = w; cap >= wt[i]; cap--) {
                dp[cap] = Math.max(dp[cap], dp[cap - wt[i]] + val[i]);
            }
        }
        System.out.println(dp[w]);
    }
}
