import java.io.*;
import java.util.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (int) st.nval;
        }
        st.nextToken();
        int k = (int) st.nval;

        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        long prefixSum = 0;
        long count = 0;
        for (int v : a) {
            prefixSum += v;
            count += prefixCount.getOrDefault(prefixSum - k, 0);
            prefixCount.merge(prefixSum, 1, Integer::sum);
        }
        System.out.println(count);
    }
}
