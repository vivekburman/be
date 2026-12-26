import java.io.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        long h = (long) st.nval;
        long[] piles = new long[n];
        long maxPile = 0;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            piles[i] = (long) st.nval;
            maxPile = Math.max(maxPile, piles[i]);
        }

        long lo = 1, hi = maxPile;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (hoursNeeded(piles, mid) <= h) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        System.out.println(lo);
    }

    private static long hoursNeeded(long[] piles, long speed) {
        long hours = 0;
        for (long p : piles) {
            hours += (p + speed - 1) / speed;
        }
        return hours;
    }
}
