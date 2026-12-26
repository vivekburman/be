import java.io.*;
import java.util.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[] arr = new int[n], dep = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            arr[i] = (int) st.nval;
        }
        for (int i = 0; i < n; i++) {
            st.nextToken();
            dep[i] = (int) st.nval;
        }
        Arrays.sort(arr);
        Arrays.sort(dep);

        int i = 0, j = 0, platforms = 0, maxPlatforms = 0;
        while (i < n && j < n) {
            if (arr[i] <= dep[j]) {
                platforms++;
                i++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
            } else {
                platforms--;
                j++;
            }
        }
        System.out.println(maxPlatforms);
    }
}
