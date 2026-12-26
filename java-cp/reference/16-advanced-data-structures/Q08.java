import java.io.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (int) st.nval;
        }

        int LOG = 1;
        while ((1 << LOG) <= n) LOG++;
        int[][] sparse = new int[LOG][n];
        sparse[0] = a.clone();
        for (int k = 1; k < LOG; k++) {
            for (int i = 0; i + (1 << k) <= n; i++) {
                sparse[k][i] = gcd(sparse[k - 1][i], sparse[k - 1][i + (1 << (k - 1))]);
            }
        }

        int[] logTable = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            logTable[i] = logTable[i / 2] + 1;
        }

        st.nextToken();
        int q = (int) st.nval;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st.nextToken();
            int l = (int) st.nval;
            st.nextToken();
            int r = (int) st.nval;
            int len = r - l + 1;
            int k = logTable[len];
            int result = gcd(sparse[k][l], sparse[k][r - (1 << k) + 1]);
            sb.append(result).append('\n');
        }
        System.out.print(sb);
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }
}
