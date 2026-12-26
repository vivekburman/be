import java.io.*;

public class Q03 {
    static int[] a;
    static int n, k;
    static int[] current;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        n = (int) st.nval;
        st.nextToken();
        k = (int) st.nval;
        a = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (int) st.nval;
        }
        current = new int[k];
        backtrack(0, 0);
        System.out.print(sb);
    }

    private static void backtrack(int start, int depth) {
        if (depth == k) {
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < k; i++) {
                if (i > 0) line.append(' ');
                line.append(current[i]);
            }
            sb.append(line).append('\n');
            return;
        }
        for (int i = start; i < n; i++) {
            current[depth] = a[i];
            backtrack(i + 1, depth + 1);
        }
    }
}
