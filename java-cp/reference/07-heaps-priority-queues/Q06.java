import java.io.*;
import java.util.*;

public class Q06 {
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

        long totalCost = 0;
        while (minHeap.size() > 1) {
            long a = minHeap.poll();
            long b = minHeap.poll();
            long cost = a + b;
            totalCost += cost;
            minHeap.offer(cost);
        }
        System.out.println(totalCost);
    }
}
