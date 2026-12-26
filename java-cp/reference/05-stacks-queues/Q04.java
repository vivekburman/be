import java.io.*;
import java.util.*;

public class Q04 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        long[] heights = new long[n + 1];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            heights[i] = (long) st.nval;
        }
        heights[n] = 0;

        Deque<Integer> stack = new ArrayDeque<>();
        long maxArea = 0;
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                long height = heights[stack.pop()];
                long width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        System.out.println(maxArea);
    }
}
