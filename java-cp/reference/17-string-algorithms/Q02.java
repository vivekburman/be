import java.io.*;
import java.util.*;

public class Q02 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String text = br.readLine().trim();
        String pattern = br.readLine().trim();

        int m = pattern.length();
        int[] pi = new int[m];
        int k = 0;
        for (int i = 1; i < m; i++) {
            while (k > 0 && pattern.charAt(i) != pattern.charAt(k)) {
                k = pi[k - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(k)) {
                k++;
            }
            pi[i] = k;
        }

        List<Integer> matches = new ArrayList<>();
        int n = text.length();
        k = 0;
        for (int i = 0; i < n; i++) {
            while (k > 0 && text.charAt(i) != pattern.charAt(k)) {
                k = pi[k - 1];
            }
            if (text.charAt(i) == pattern.charAt(k)) {
                k++;
            }
            if (k == m) {
                matches.add(i - m + 1);
                k = pi[k - 1];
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
