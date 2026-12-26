import java.io.*;
import java.util.*;

public class Q07 {
    static int[] candidates;
    static int n;
    static List<Integer> path = new ArrayList<>();
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        n = (int) st.nval;
        st.nextToken();
        int target = (int) st.nval;
        candidates = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            candidates[i] = (int) st.nval;
        }
        backtrack(0, target);
        System.out.print(sb);
    }

    private static void backtrack(int start, int remaining) {
        if (remaining == 0) {
            StringBuilder line = new StringBuilder();
            for (int i = 0; i < path.size(); i++) {
                if (i > 0) line.append(' ');
                line.append(path.get(i));
            }
            sb.append(line).append('\n');
            return;
        }
        for (int i = start; i < n; i++) {
            if (candidates[i] > remaining) break;
            path.add(candidates[i]);
            backtrack(i, remaining - candidates[i]);
            path.remove(path.size() - 1);
        }
    }
}
