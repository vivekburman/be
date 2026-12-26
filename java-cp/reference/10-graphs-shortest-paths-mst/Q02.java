import java.io.*;
import java.util.*;

public class Q02 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;
        int[] eu = new int[m], ev = new int[m], ew = new int[m];
        for (int i = 0; i < m; i++) {
            st.nextToken();
            eu[i] = (int) st.nval;
            st.nextToken();
            ev[i] = (int) st.nval;
            st.nextToken();
            ew[i] = (int) st.nval;
        }
        st.nextToken();
        int s = (int) st.nval;

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[s] = 0;
        for (int iter = 0; iter < n - 1; iter++) {
            for (int i = 0; i < m; i++) {
                if (dist[eu[i]] != Long.MAX_VALUE && dist[eu[i]] + ew[i] < dist[ev[i]]) {
                    dist[ev[i]] = dist[eu[i]] + ew[i];
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(' ');
            sb.append(dist[i] == Long.MAX_VALUE ? -1 : dist[i]);
        }
        System.out.println(sb);
    }
}
