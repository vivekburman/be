import java.io.*;

public class Q05 {
    static int[] digits;
    static int targetSum;
    static long[][] memo;
    static boolean[][] computed;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        long n = (long) st.nval;
        st.nextToken();
        targetSum = (int) st.nval;

        String s = Long.toString(n);
        digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) digits[i] = s.charAt(i) - '0';

        memo = new long[digits.length][targetSum + 1];
        computed = new boolean[digits.length][targetSum + 1];

        long count = solve(0, 0, true);
        System.out.println(count);
    }

    static long solve(int pos, int sumSoFar, boolean tight) {
        if (sumSoFar > targetSum) return 0;
        if (pos == digits.length) {
            return sumSoFar == targetSum ? 1 : 0;
        }
        if (!tight && computed[pos][sumSoFar]) {
            return memo[pos][sumSoFar];
        }

        int limit = tight ? digits[pos] : 9;
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            total += solve(pos + 1, sumSoFar + d, tight && d == limit);
        }

        if (!tight) {
            memo[pos][sumSoFar] = total;
            computed[pos][sumSoFar] = true;
        }
        return total;
    }
}
