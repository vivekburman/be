import java.io.*;

public class Q04 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int min = (int) st.nval;
        int max = min;
        for (int i = 1; i < n; i++) {
            st.nextToken();
            int v = (int) st.nval;
            if (v < min) min = v;
            if (v > max) max = v;
        }
        System.out.println(min + " " + max);
    }
}
