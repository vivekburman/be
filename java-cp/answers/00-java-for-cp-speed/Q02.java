import java.io.*;
import java.util.*;

public class Q02 {
    public static void main(String[] args) throws IOException {
        // your code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] arr = Arrays.stream(br.readLine().trim().split(" ")).mapToInt(Integer::parseInt).toArray();
        Arrays.sort(arr);
        StringBuilder builder = new StringBuilder();
        for(int x: arr) {
            // how to print a space separated string?
            builder.append(x).append(" ");
        }
        System.out.println(builder.toString().trim());
    }
}
