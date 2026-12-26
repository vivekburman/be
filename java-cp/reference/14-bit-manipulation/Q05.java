import java.io.*;

public class Q05 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        long n = (long) st.nval;
        boolean isPower = n > 0 && (n & (n - 1)) == 0;
        System.out.println(isPower ? "YES" : "NO");
    }
}
