import java.io.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            a[i] = (long) st.nval;
        }
        st.nextToken();
        long target = (long) st.nval;

        int left = 0, right = n - 1;
        int ansI = -1, ansJ = -1;
        while (left < right) {
            long sum = a[left] + a[right];
            if (sum == target) {
                ansI = left;
                ansJ = right;
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        if (ansI == -1) {
            System.out.println(-1);
        } else {
            System.out.println((ansI + 1) + " " + (ansJ + 1));
        }
    }
}
