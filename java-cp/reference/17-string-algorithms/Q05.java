import java.io.*;
import java.util.*;

public class Q05 {
    static final long BASE = 131;
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String text = br.readLine().trim();
        String pattern = br.readLine().trim();

        int n = text.length();
        int m = pattern.length();
        List<Integer> matches = new ArrayList<>();

        if (m <= n && m > 0) {
            long patternHash = 0;
            long pow = 1;
            for (int i = 0; i < m; i++) {
                patternHash = (patternHash * BASE + pattern.charAt(i)) % MOD;
                if (i < m - 1) pow = (pow * BASE) % MOD;
            }

            long windowHash = 0;
            for (int i = 0; i < m; i++) {
                windowHash = (windowHash * BASE + text.charAt(i)) % MOD;
            }

            for (int i = 0; i + m <= n; i++) {
                if (i > 0) {
                    windowHash = (windowHash - (text.charAt(i - 1) * pow) % MOD + MOD) % MOD;
                    windowHash = (windowHash * BASE + text.charAt(i + m - 1)) % MOD;
                }
                if (windowHash == patternHash && text.regionMatches(i, pattern, 0, m)) {
                    matches.add(i);
                }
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
