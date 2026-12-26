import java.io.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        final long MOD = 1_000_000_007L;

        if (n == 0) {
            System.out.println(1);
            return;
        }

        long prev2 = 1, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            long cur = (prev1 + prev2) % MOD;
            prev2 = prev1;
            prev1 = cur;
        }
        System.out.println(prev1);
    }
}
