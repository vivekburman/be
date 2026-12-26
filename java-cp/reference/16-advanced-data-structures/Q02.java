import java.io.*;

public class Q02 {
    static int[] tree;
    static int n;
    static final int INF = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        n = (int) st.nval;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (int) st.nval;
        }
        tree = new int[4 * n];
        build(1, 0, n - 1, a);

        st.nextToken();
        int q = (int) st.nval;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st.nextToken();
            String op = st.sval;
            if (op.equals("UPDATE")) {
                st.nextToken();
                int idx = (int) st.nval;
                st.nextToken();
                int val = (int) st.nval;
                update(1, 0, n - 1, idx, val);
            } else {
                st.nextToken();
                int l = (int) st.nval;
                st.nextToken();
                int r = (int) st.nval;
                sb.append(query(1, 0, n - 1, l, r)).append('\n');
            }
        }
        System.out.print(sb);
    }

    static void build(int node, int lo, int hi, int[] a) {
        if (lo == hi) {
            tree[node] = a[lo];
            return;
        }
        int mid = (lo + hi) / 2;
        build(2 * node, lo, mid, a);
        build(2 * node + 1, mid + 1, hi, a);
        tree[node] = Math.min(tree[2 * node], tree[2 * node + 1]);
    }

    static void update(int node, int lo, int hi, int idx, int val) {
        if (lo == hi) {
            tree[node] = val;
            return;
        }
        int mid = (lo + hi) / 2;
        if (idx <= mid) {
            update(2 * node, lo, mid, idx, val);
        } else {
            update(2 * node + 1, mid + 1, hi, idx, val);
        }
        tree[node] = Math.min(tree[2 * node], tree[2 * node + 1]);
    }

    static int query(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) return INF;
        if (l <= lo && hi <= r) return tree[node];
        int mid = (lo + hi) / 2;
        return Math.min(query(2 * node, lo, mid, l, r), query(2 * node + 1, mid + 1, hi, l, r));
    }
}
