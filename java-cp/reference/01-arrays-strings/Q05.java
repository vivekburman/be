import java.io.*;

public class Q05 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        long target = (long) st.nval;
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (long) st.nval;
        }

        int left = 0;
        long windowSum = 0;
        int best = Integer.MAX_VALUE;
        for (int right = 0; right < n; right++) {
            windowSum += a[right];
            while (windowSum >= target) {
                best = Math.min(best, right - left + 1);
                windowSum -= a[left];
                left++;
            }
        }
        System.out.println(best == Integer.MAX_VALUE ? 0 : best);
    }
}
