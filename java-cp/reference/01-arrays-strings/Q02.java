import java.io.*;

public class Q02 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int q = (int) st.nval;
        long[] diff = new long[n + 2];
        for (int i = 0; i < q; i++) {
            st.nextToken();
            int l = (int) st.nval;
            st.nextToken();
            int r = (int) st.nval;
            st.nextToken();
            long v = (long) st.nval;
            diff[l] += v;
            diff[r + 1] -= v;
        }
        StringBuilder sb = new StringBuilder();
        long running = 0;
        for (int i = 1; i <= n; i++) {
            running += diff[i];
            if (i > 1) sb.append(' ');
            sb.append(running);
        }
        System.out.println(sb);
    }
}
