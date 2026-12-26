import java.io.*;

public class Q06 {
    static int[] digits;
    static int targetDigit;
    static long[][] memo;
    static boolean[][] computed;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        long n = (long) st.nval;
        st.nextToken();
        targetDigit = (int) st.nval;

        String s = Long.toString(n);
        digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) digits[i] = s.charAt(i) - '0';

        memo = new long[digits.length][2];
        computed = new boolean[digits.length][2];

        long count = solve(0, false, true);
        System.out.println(count);
    }

    static long solve(int pos, boolean seen, boolean tight) {
        if (pos == digits.length) {
            return seen ? 1 : 0;
        }
        int seenIdx = seen ? 1 : 0;
        if (!tight && computed[pos][seenIdx]) {
            return memo[pos][seenIdx];
        }

        int limit = tight ? digits[pos] : 9;
        long total = 0;
        for (int d = 0; d <= limit; d++) {
            boolean nextSeen = seen || (d == targetDigit);
            total += solve(pos + 1, nextSeen, tight && d == limit);
        }

        if (!tight) {
            memo[pos][seenIdx] = total;
            computed[pos][seenIdx] = true;
        }
        return total;
    }
}
