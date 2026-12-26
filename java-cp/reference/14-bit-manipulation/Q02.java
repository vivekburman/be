import java.io.*;

public class Q02 {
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

        int result = 0;
        for (int bit = 0; bit < 32; bit++) {
            int count = 0;
            for (int v : a) {
                if (((v >> bit) & 1) == 1) count++;
            }
            if (count % 3 != 0) {
                result |= (1 << bit);
            }
        }
        System.out.println(result);
    }
}
