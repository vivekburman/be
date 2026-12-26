import java.io.*;

public class Q07 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        long value = (long) st.nval;
        st.nextToken();
        long mod = (long) st.nval;
        st.nextToken();
        int q = (int) st.nval;

        for (int i = 0; i < q; i++) {
            st.nextToken();
            String op = st.sval;
            st.nextToken();
            long x = (long) st.nval;
            x %= mod;
            if (op.equals("ADD")) {
                value = ((value + x) % mod + mod) % mod;
            } else if (op.equals("SUB")) {
                value = ((value - x) % mod + mod) % mod;
            } else {
                value = ((value * x) % mod + mod) % mod;
            }
        }
        System.out.println(value);
    }
}
