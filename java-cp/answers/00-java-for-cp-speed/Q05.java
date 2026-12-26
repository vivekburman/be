import java.io.*;

public class Q05 {
    public static void main(String[] args) throws IOException {
        // your code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < n; i++) {
            builder.append(new StringBuilder(br.readLine().trim()).reverse()).append("\n");
        }
        System.out.println(builder.toString().trim());
    }
}
