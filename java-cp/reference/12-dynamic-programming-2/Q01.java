import java.io.*;
import java.util.*;

public class Q01 {
    static List<List<Integer>> adj;
    static int diameter = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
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

        height(0, -1);
        System.out.println(diameter);
    }

    static int height(int u, int parent) {
        int best1 = 0, best2 = 0;
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            int h = height(v, u);
            if (h > best1) {
                best2 = best1;
                best1 = h;
            } else if (h > best2) {
                best2 = h;
            }
        }
        diameter = Math.max(diameter, best1 + best2);
        return best1 + 1;
    }
}
