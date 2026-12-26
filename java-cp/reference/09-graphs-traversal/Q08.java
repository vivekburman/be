import java.io.*;
import java.util.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[n];
        for (int i = 0; i < m; i++) {
            st.nextToken();
            int u = (int) st.nval;
            st.nextToken();
            int v = (int) st.nval;
            adj.get(u).add(v);
            indegree[v]++;
        }

        PriorityQueue<Integer> available = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) available.offer(i);
        }

        StringBuilder sb = new StringBuilder();
        boolean first = true;
        while (!available.isEmpty()) {
            int u = available.poll();
            if (!first) sb.append(' ');
            sb.append(u);
            first = false;
            for (int v : adj.get(u)) {
                indegree[v]--;
                if (indegree[v] == 0) available.offer(v);
            }
        }
        System.out.println(sb);
    }
}
