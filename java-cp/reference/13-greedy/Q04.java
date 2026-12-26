import java.io.*;
import java.util.*;

public class Q04 {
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
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));

        int removed = 0;
        long lastEnd = Long.MIN_VALUE;
        for (int[] interval : intervals) {
            if (interval[0] >= lastEnd) {
                lastEnd = interval[1];
            } else {
                removed++;
            }
        }
        System.out.println(removed);
    }
}
