import java.io.*;
import java.util.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            st.nextToken();
            set.add((int) st.nval);
        }
        st.nextToken();
        int q = (int) st.nval;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st.nextToken();
            String op = st.sval;
            st.nextToken();
            int v = (int) st.nval;
            Integer result;
            switch (op) {
                case "FLOOR": result = set.floor(v); break;
                case "CEILING": result = set.ceiling(v); break;
                case "HIGHER": result = set.higher(v); break;
                case "LOWER": result = set.lower(v); break;
                default: result = null;
            }
            sb.append(result == null ? "NONE" : result.toString()).append('\n');
        }
        System.out.print(sb);
    }
}
