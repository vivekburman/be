import java.io.*;

public class Q02 {
    static int[] a;
    static boolean[] used;
    static int[] current;
    static int n;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        n = (int) st.nval;
        a = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (int) st.nval;
        }
        used = new boolean[n];
        current = new int[n];
        backtrack(0);
        System.out.print(sb);
    }

    private static void backtrack(int depth) {
        if (depth == n) {
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i > 0) line.append(' ');
                line.append(current[i]);
            }
            sb.append(line).append('\n');
            return;
        }
        for (int i = 0; i < n; i++) {
            if (used[i]) continue;
            used[i] = true;
            current[depth] = a[i];
            backtrack(depth + 1);
            used[i] = false;
        }
    }
}
