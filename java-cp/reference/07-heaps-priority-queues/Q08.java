import java.io.*;
import java.util.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; i++) {
            st.nextToken();
            maxHeap.offer((int) st.nval);
        }

        while (maxHeap.size() > 1) {
            int a = maxHeap.poll();
            int b = maxHeap.poll();
            if (a != b) {
                maxHeap.offer(a - b);
            }
        }
        System.out.println(maxHeap.isEmpty() ? 0 : maxHeap.peek());
    }
}
