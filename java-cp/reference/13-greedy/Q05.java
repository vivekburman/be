import java.io.*;
import java.util.*;

public class Q05 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        PriorityQueue<Long> minHeap = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            st.nextToken();
            minHeap.offer((long) st.nval);
        }

        long totalLength = 0;
        while (minHeap.size() > 1) {
            long a = minHeap.poll();
            long b = minHeap.poll();
            long combined = a + b;
            totalLength += combined;
            minHeap.offer(combined);
        }
        System.out.println(totalLength);
    }
}
