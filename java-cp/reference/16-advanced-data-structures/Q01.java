import java.io.*;

public class Q01 {
    static long[] bit;
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        n = (int) st.nval;
        bit = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            st.nextToken();
            update(i, (long) st.nval);
        }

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
                long delta = (long) st.nval;
                update(idx, delta);
            } else {
                st.nextToken();
                int l = (int) st.nval;
                st.nextToken();
                int r = (int) st.nval;
                sb.append(query(r) - query(l - 1)).append('\n');
            }
        }
        System.out.print(sb);
    }

    static void update(int i, long delta) {
        for (; i <= n; i += i & (-i)) {
            bit[i] += delta;
        }
    }

    static long query(int i) {
        long sum = 0;
        for (; i > 0; i -= i & (-i)) {
            sum += bit[i];
        }
        return sum;
    }
}
