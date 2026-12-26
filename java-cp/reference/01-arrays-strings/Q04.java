import java.io.*;

public class Q04 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int k = (int) st.nval;
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (long) st.nval;
        }
        long windowSum = 0;
        for (int i = 0; i < k; i++) windowSum += a[i];
        long maxSum = windowSum;
        for (int i = k; i < n; i++) {
            windowSum += a[i] - a[i - k];
            if (windowSum > maxSum) maxSum = windowSum;
        }
        System.out.println(maxSum);
    }
}
