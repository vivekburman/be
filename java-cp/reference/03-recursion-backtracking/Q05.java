import java.io.*;

public class Q05 {
    static int n;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine().trim());
        backtrack(new StringBuilder(), 0, 0);
        System.out.print(sb);
    }

    private static void backtrack(StringBuilder cur, int open, int close) {
        if (cur.length() == 2 * n) {
            sb.append(cur).append('\n');
            return;
        }
        if (open < n) {
            cur.append('(');
            backtrack(cur, open + 1, close);
            cur.deleteCharAt(cur.length() - 1);
        }
        if (close < open) {
            cur.append(')');
            backtrack(cur, open, close + 1);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
