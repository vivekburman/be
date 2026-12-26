import java.io.*;
import java.util.*;

public class Q03 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] words = br.readLine().trim().split("\\s+");

        Set<String> seen = new LinkedHashSet<>();
        for (int i = 0; i < n; i++) {
            seen.add(words[i]);
        }

        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (String w : seen) {
            if (!first) sb.append(' ');
            sb.append(w);
            first = false;
        }
        System.out.println(sb);
    }
}
