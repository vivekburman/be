import java.io.*;
import java.util.*;

public class Q07 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int r = (int) st.nval;
        st.nextToken();
        int c = (int) st.nval;
        int[][] matrix = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                st.nextToken();
                matrix[i][j] = (int) st.nval;
            }
        }
        st.nextToken();
        int k = (int) st.nval;

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(e -> e[0]));
        for (int i = 0; i < r; i++) {
            minHeap.offer(new int[]{matrix[i][0], i, 0});
        }

        int result = -1;
        for (int count = 0; count < k; count++) {
            int[] top = minHeap.poll();
            result = top[0];
            int row = top[1], col = top[2];
            if (col + 1 < c) {
                minHeap.offer(new int[]{matrix[row][col + 1], row, col + 1});
            }
        }
        System.out.println(result);
    }
}
