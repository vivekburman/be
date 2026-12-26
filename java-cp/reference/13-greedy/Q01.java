import java.io.*;
import java.util.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[][] activities = new int[n][2];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            activities[i][0] = (int) st.nval;
            st.nextToken();
            activities[i][1] = (int) st.nval;
        }
        Arrays.sort(activities, Comparator.comparingInt(a -> a[1]));

        int count = 0;
        int lastEnd = Integer.MIN_VALUE;
        for (int[] a : activities) {
            if (a[0] >= lastEnd) {
                count++;
                lastEnd = a[1];
            }
        }
        System.out.println(count);
    }
}
