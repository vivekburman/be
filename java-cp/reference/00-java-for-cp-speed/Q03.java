import java.io.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int t = (int) st.nval;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            st.nextToken();
            long a = (long) st.nval;
            st.nextToken();
            long b = (long) st.nval;
            sb.append(a + b).append('\n');
        }
        System.out.print(sb);
    }
}
