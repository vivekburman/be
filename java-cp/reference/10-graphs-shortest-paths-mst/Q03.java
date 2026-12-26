import java.io.*;
import java.util.*;

public class Q03 {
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

        boolean negativeCycle = false;
        for (int i = 0; i < m; i++) {
            if (dist[eu[i]] != Long.MAX_VALUE && dist[eu[i]] + ew[i] < dist[ev[i]]) {
                negativeCycle = true;
                break;
            }
        }
        System.out.println(negativeCycle ? "YES" : "NO");
    }
}
