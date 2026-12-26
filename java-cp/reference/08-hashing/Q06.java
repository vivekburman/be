import java.io.*;
import java.util.*;

public class Q06 {
    static int capacity;
    static LinkedHashMap<Integer, Integer> cache;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);

        st.nextToken();
        capacity = (int) st.nval;
        cache = new LinkedHashMap<Integer, Integer>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > capacity;
            }
        };

        st.nextToken();
        int q = (int) st.nval;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st.nextToken();
            String op = st.sval;
            if (op.equals("PUT")) {
                st.nextToken();
                int k = (int) st.nval;
                st.nextToken();
                int v = (int) st.nval;
                cache.put(k, v);
            } else {
                st.nextToken();
                int k = (int) st.nval;
                Integer v = cache.get(k);
                sb.append(v == null ? -1 : v).append('\n');
            }
        }
        System.out.print(sb);
    }
}
