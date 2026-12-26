import java.io.*;
import java.util.*;

public class Q05 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;

        PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> hi = new PriorityQueue<>();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            st.nextToken();
            int v = (int) st.nval;

            if (lo.isEmpty() || v <= lo.peek()) {
                lo.offer(v);
            } else {
                hi.offer(v);
            }

            if (lo.size() > hi.size() + 1) {
                hi.offer(lo.poll());
            } else if (hi.size() > lo.size()) {
                lo.offer(hi.poll());
            }

            double median;
            if (lo.size() > hi.size()) {
                median = lo.peek();
            } else {
                median = (lo.peek() + hi.peek()) / 2.0;
            }
            sb.append(String.format("%.1f", median)).append('\n');
        }
        System.out.print(sb);
    }
}
