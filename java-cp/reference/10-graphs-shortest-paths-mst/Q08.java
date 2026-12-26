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
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < m; i++) {
            st.nextToken();
            int u = (int) st.nval;
            st.nextToken();
            int v = (int) st.nval;
            st.nextToken();
            int w = (int) st.nval;
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        boolean[] inMst = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e[1]));
        pq.offer(new int[]{0, 0});
        long totalWeight = 0;
        int verticesUsed = 0;

        while (!pq.isEmpty() && verticesUsed < n) {
            int[] top = pq.poll();
            int u = top[0], w = top[1];
            if (inMst[u]) continue;
            inMst[u] = true;
            totalWeight += w;
            verticesUsed++;
            for (int[] edge : adj.get(u)) {
                int v = edge[0], ew = edge[1];
                if (!inMst[v]) {
                    pq.offer(new int[]{v, ew});
                }
            }
        }
        System.out.println(totalWeight);
    }
}
