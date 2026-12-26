import java.io.*;
import java.util.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int k = (int) st.nval;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (int) st.nval;
        }

        Map<Integer, Integer> freq = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (int i = 0; i < n; i++) {
            freq.merge(a[i], 1, Integer::sum);
            if (i >= k) {
                int out = a[i - k];
                int newCount = freq.get(out) - 1;
                if (newCount == 0) freq.remove(out);
                else freq.put(out, newCount);
            }
            if (i >= k - 1) {
                if (!first) sb.append(' ');
                sb.append(freq.size());
                first = false;
            }
        }
        System.out.println(sb);
    }
}
