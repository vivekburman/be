import java.io.*;
import java.util.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        long[][] points = new long[n][2];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            points[i][0] = (long) st.nval;
            st.nextToken();
            points[i][1] = (long) st.nval;
        }
        st.nextToken();
        int k = (int) st.nval;

        PriorityQueue<long[]> maxHeap = new PriorityQueue<>(
                (p1, p2) -> Long.compare(distSq(p2), distSq(p1))
        );
        for (long[] p : points) {
            maxHeap.offer(p);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        List<long[]> result = new ArrayList<>(maxHeap);
        result.sort((p1, p2) -> {
            long d1 = distSq(p1), d2 = distSq(p2);
            if (d1 != d2) return Long.compare(d1, d2);
            if (p1[0] != p2[0]) return Long.compare(p1[0], p2[0]);
            return Long.compare(p1[1], p2[1]);
        });

        StringBuilder sb = new StringBuilder();
        for (long[] p : result) {
            sb.append(p[0]).append(' ').append(p[1]).append('\n');
        }
        System.out.print(sb);
    }

    static long distSq(long[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }
}
