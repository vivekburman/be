import java.io.*;
import java.util.*;

public class Q06 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int k = (int) st.nval;
        int[] counts = new int[k];
        int remainingTasks = 0;
        for (int i = 0; i < k; i++) {
            st.nextToken();
            counts[i] = (int) st.nval;
            remainingTasks += counts[i];
        }
        st.nextToken();
        int coolDown = (int) st.nval;

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int c : counts) {
            if (c > 0) maxHeap.offer(c);
        }
        Deque<int[]> cooling = new ArrayDeque<>();

        int time = 0;
        while (remainingTasks > 0) {
            time++;
            while (!cooling.isEmpty() && cooling.peek()[1] == time) {
                maxHeap.offer(cooling.poll()[0]);
            }
            if (!maxHeap.isEmpty()) {
                int cnt = maxHeap.poll() - 1;
                remainingTasks--;
                if (cnt > 0) {
                    cooling.offer(new int[]{cnt, time + coolDown + 1});
                }
            }
        }
        System.out.println(time);
    }
}
