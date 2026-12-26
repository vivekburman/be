import java.io.*;
import java.util.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;
        List<List<Integer>> adj = new ArrayList<>();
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

        boolean[] visited = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(s);
        visited[s] = true;
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            if (!first) sb.append(' ');
            sb.append(u);
            first = false;
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.offer(v);
                }
            }
        }
        System.out.println(sb);
    }
}
