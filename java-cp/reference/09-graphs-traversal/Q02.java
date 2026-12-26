import java.io.*;
import java.util.*;

public class Q02 {
    static List<List<Integer>> adj;
    static boolean[] visited;
    static StringBuilder sb = new StringBuilder();
    static boolean first = true;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < m; i++) {
            st.nextToken();
            int u = (int) st.nval;
            st.nextToken();
            int v = (int) st.nval;
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        for (List<Integer> list : adj) Collections.sort(list);
        st.nextToken();
        int s = (int) st.nval;

        visited = new boolean[n];
        dfs(s);
        System.out.println(sb);
    }

    static void dfs(int u) {
        visited[u] = true;
        if (!first) sb.append(' ');
        sb.append(u);
        first = false;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(v);
            }
        }
    }
}
