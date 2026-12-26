import java.io.*;

public class Q06 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int a = (int) st.nval;
        st.nextToken();
        int b = (int) st.nval;
        System.out.println(Integer.bitCount(a ^ b));
    }
}
