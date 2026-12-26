import java.io.*;
import java.util.*;

public class Q02 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            String word = br.readLine().trim();
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        StringBuilder sb = new StringBuilder();
        for (List<String> group : groups.values()) {
            sb.append(String.join(" ", group)).append('\n');
        }
        System.out.print(sb);
    }
}
