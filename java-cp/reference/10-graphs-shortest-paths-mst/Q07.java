import java.io.*;
import java.util.*;

public class Q07 {
    static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;
        int[][] edges = new int[m][3];
        for (int i = 0; i < m; i++) {
            st.nextToken();
            edges[i][0] = (int) st.nval;
            st.nextToken();
            edges[i][1] = (int) st.nval;
            st.nextToken();
            edges[i][2] = (int) st.nval;
        }
        Arrays.sort(edges, Comparator.comparingInt(e -> e[2]));

        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        long totalWeight = 0;
        int edgesUsed = 0;
        for (int[] e : edges) {
            int ru = find(e[0]), rv = find(e[1]);
            if (ru != rv) {
                parent[ru] = rv;
                totalWeight += e[2];
                edgesUsed++;
                if (edgesUsed == n - 1) break;
            }
        }
        System.out.println(totalWeight);
    }

    static int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }
}
