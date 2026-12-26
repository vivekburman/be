import java.io.*;
import java.util.Arrays;

public class Q03 {
    public static void main(String[] args) throws IOException {
        // your code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        for(int i = 0; i < t; i++) {
            System.out.println(Arrays.stream(br.readLine().trim().split(" ")).mapToInt(Integer::parseInt).sum());
        }
    }
}
