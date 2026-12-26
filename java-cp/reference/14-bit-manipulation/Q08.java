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
        st.nextToken();
        int target = (int) st.nval;

        boolean found = false;
        int fullMask = 1 << n;
        for (int mask = 0; mask < fullMask; mask++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += a[i];
                }
            }
            if (sum == target) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "YES" : "NO");
    }
}
