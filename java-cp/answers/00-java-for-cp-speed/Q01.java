import java.io.*;
import java.util.Arrays;

public class Q01 {
    public static void main(String[] args) throws IOException {
        // your code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        // somehow convert it to stream of Integer::class?
        int[] arr = Arrays.stream(br.readLine().trim().split(" ")).mapToInt(Integer::parseInt).toArray();
        long sum = 0;
        for(int a: arr) {
            sum += a;
        }
        System.out.println(sum);
    }
}
