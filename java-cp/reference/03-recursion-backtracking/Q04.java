import java.io.*;

public class Q04 {
    static int n;
    static boolean[] cols;
    static boolean[] diag1;
    static boolean[] diag2;
    static long count = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine().trim());
        cols = new boolean[n];
        diag1 = new boolean[2 * n + 1];
        diag2 = new boolean[2 * n + 1];
        solve(0);
        System.out.println(count);
    }

    private static void solve(int row) {
        if (row == n) {
            count++;
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row + col;
            int d2 = row - col + n;
            if (cols[col] || diag1[d1] || diag2[d2]) continue;
            cols[col] = diag1[d1] = diag2[d2] = true;
            solve(row + 1);
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }
}
