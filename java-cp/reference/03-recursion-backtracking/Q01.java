import java.io.*;
import java.util.*;

public class Q01 {
    static int[] a;
    static int n;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        n = (int) st.nval;
        a = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (int) st.nval;
        }
        generate(0, new ArrayList<>());
        System.out.print(sb);
    }

    private static void generate(int index, List<Integer> current) {
        if (index == n) {
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < current.size(); i++) {
                if (i > 0) line.append(' ');
                line.append(current.get(i));
            }
            sb.append(line).append('\n');
            return;
        }
        generate(index + 1, current);
        current.add(a[index]);
        generate(index + 1, current);
        current.remove(current.size() - 1);
    }
}
