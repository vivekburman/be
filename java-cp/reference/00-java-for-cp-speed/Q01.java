import java.io.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        long sum = 0;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            sum += (long) st.nval;
        }
        System.out.println(sum);
    }
}
