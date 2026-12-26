import java.io.*;
import java.util.*;

public class Q04 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int k = (int) st.nval;
        int[][] arrays = new int[k][];
        for (int i = 0; i < k; i++) {
            st.nextToken();
            int len = (int) st.nval;
            arrays[i] = new int[len];
            for (int j = 0; j < len; j++) {
                st.nextToken();
                arrays[i][j] = (int) st.nval;
            }
        }

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(e -> e[0]));
        for (int i = 0; i < k; i++) {
            if (arrays[i].length > 0) {
                minHeap.offer(new int[]{arrays[i][0], i, 0});
            }
        }

        StringBuilder sb = new StringBuilder();
        boolean first = true;
        while (!minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            if (!first) sb.append(' ');
            sb.append(top[0]);
            first = false;
            int arrIdx = top[1], elemIdx = top[2];
            if (elemIdx + 1 < arrays[arrIdx].length) {
                minHeap.offer(new int[]{arrays[arrIdx][elemIdx + 1], arrIdx, elemIdx + 1});
            }
        }
        System.out.println(sb);
    }
}
