import java.io.*;
import java.util.*;

public class Q05 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;
        int[] fu = new int[m], fv = new int[m], fw = new int[m];
        for (int i = 0; i < m; i++) {
            st.nextToken();
            fu[i] = (int) st.nval;
            st.nextToken();
            fv[i] = (int) st.nval;
            st.nextToken();
            fw[i] = (int) st.nval;
        }
        st.nextToken();
        int src = (int) st.nval;
        st.nextToken();
        int dst = (int) st.nval;
        st.nextToken();
        int k = (int) st.nval;

        final int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int round = 0; round <= k; round++) {
            int[] next = dist.clone();
            for (int i = 0; i < m; i++) {
                if (dist[fu[i]] != INF && dist[fu[i]] + fw[i] < next[fv[i]]) {
                    next[fv[i]] = dist[fu[i]] + fw[i];
                }
            }
            dist = next;
        }

        System.out.println(dist[dst] >= INF ? -1 : dist[dst]);
    }
}
