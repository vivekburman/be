import java.io.*;

public class Q09 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int k = (int) st.nval;
        long[] a = new long[n];
        long maxVal = 0, total = 0;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (long) st.nval;
            maxVal = Math.max(maxVal, a[i]);
            total += a[i];
        }

        long lo = maxVal, hi = total;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (partsNeeded(a, mid) <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        System.out.println(lo);
    }

    private static int partsNeeded(long[] a, long maxSum) {
        int parts = 1;
        long current = 0;
        for (long v : a) {
            if (current + v > maxSum) {
                parts++;
                current = v;
            } else {
                current += v;
            }
        }
        return parts;
    }
}
