import java.io.*;
import java.util.*;

public class Q04 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String text = br.readLine().trim();
        String pattern = br.readLine().trim();

        String combined = pattern + "#" + text;
        int n = combined.length();
        int[] z = new int[n];
        int l = 0, r = 0;
        for (int i = 1; i < n; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]);
            }
            while (i + z[i] < n && combined.charAt(z[i]) == combined.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }

        int m = pattern.length();
        List<Integer> matches = new ArrayList<>();
        for (int i = m + 1; i < n; i++) {
            if (z[i] == m) {
                matches.add(i - m - 1);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(matches.size()).append('\n');
        for (int i = 0; i < matches.size(); i++) {
            if (i > 0) sb.append(' ');
            sb.append(matches.get(i));
        }
        System.out.println(sb);
    }
}
