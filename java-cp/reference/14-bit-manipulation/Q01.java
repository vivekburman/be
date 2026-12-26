import java.io.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int result = 0;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            result ^= (int) st.nval;
        }
        System.out.println(result);
    }
}
