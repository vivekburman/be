import java.io.*;

public class Q07 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        if (n == 0) {
            System.out.println(-1);
        } else {
            System.out.println(Integer.numberOfTrailingZeros(n));
        }
    }
}
