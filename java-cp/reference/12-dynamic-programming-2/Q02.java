import java.io.*;
import java.util.*;

public class Q02 {
    static List<List<Integer>> adj;
    static long[] weight;
    static long[] dpIncl, dpExcl;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        weight = new long[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            weight[i] = (long) st.nval;
        }
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < n - 1; i++) {
            st.nextToken();
            int u = (int) st.nval;
            st.nextToken();
            int v = (int) st.nval;
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        dpIncl = new long[n];
        dpExcl = new long[n];
        dfs(0, -1);
        System.out.println(Math.max(dpIncl[0], dpExcl[0]));
    }

    static void dfs(int u, int parent) {
        dpIncl[u] = weight[u];
        dpExcl[u] = 0;
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            dfs(v, u);
            dpIncl[u] += dpExcl[v];
            dpExcl[u] += Math.max(dpIncl[v], dpExcl[v]);
        }
    }
}
