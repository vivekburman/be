import java.io.*;
import java.util.*;

public class Q07 {
    static long[] bit;
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        n = (int) st.nval;
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (long) st.nval;
        }

        long[] sorted = a.clone();
        Arrays.sort(sorted);
        Map<Long, Integer> rank = new HashMap<>();
        int r = 0;
        for (long v : sorted) {
            if (!rank.containsKey(v)) {
                rank.put(v, ++r);
            }
        }

        bit = new long[n + 1];
        long inversions = 0;
        for (int i = 0; i < n; i++) {
            int rk = rank.get(a[i]);
            inversions += i - query(rk);
            update(rk, 1);
        }
        System.out.println(inversions);
    }

    static void update(int i, long delta) {
        for (; i <= n; i += i & (-i)) {
            bit[i] += delta;
        }
    }

    static long query(int i) {
        long sum = 0;
        for (; i > 0; i -= i & (-i)) {
            sum += bit[i];
        }
        return sum;
    }
}
