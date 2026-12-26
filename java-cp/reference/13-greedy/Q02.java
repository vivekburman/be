import java.io.*;
import java.util.*;

public class Q02 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[][] intervals = new int[n][2];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            intervals[i][0] = (int) st.nval;
            st.nextToken();
            intervals[i][1] = (int) st.nval;
        }
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        List<int[]> merged = new ArrayList<>();
        for (int[] interval : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int[] interval : merged) {
            sb.append(interval[0]).append(' ').append(interval[1]).append('\n');
        }
        System.out.print(sb);
    }
}
