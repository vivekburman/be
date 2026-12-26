import java.io.*;
import java.util.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine().trim();
        int n = s.length();

        Integer[] saBoxed = new Integer[n];
        int[] rank = new int[n];
        int[] tmp = new int[n];
        for (int i = 0; i < n; i++) {
            saBoxed[i] = i;
            rank[i] = s.charAt(i);
        }

        for (int k = 1; k < n; k *= 2) {
            final int kk = k;
            final int[] r = rank.clone();
            Comparator<Integer> cmp = (a, b) -> {
                if (r[a] != r[b]) return r[a] - r[b];
                int ra = a + kk < n ? r[a + kk] : -1;
                int rb = b + kk < n ? r[b + kk] : -1;
                return ra - rb;
            };
            Arrays.sort(saBoxed, cmp);

            tmp[saBoxed[0]] = 0;
            for (int i = 1; i < n; i++) {
                tmp[saBoxed[i]] = tmp[saBoxed[i - 1]] + (cmp.compare(saBoxed[i - 1], saBoxed[i]) < 0 ? 1 : 0);
            }
            rank = tmp.clone();

            if (rank[saBoxed[n - 1]] == n - 1) break;
        }

        int[] sa = new int[n];
        int[] rankOf = new int[n];
        for (int i = 0; i < n; i++) {
            sa[i] = saBoxed[i];
            rankOf[sa[i]] = i;
        }

        int[] lcp = new int[n];
        int h = 0;
        for (int i = 0; i < n; i++) {
            if (rankOf[i] > 0) {
                int j = sa[rankOf[i] - 1];
                while (i + h < n && j + h < n && s.charAt(i + h) == s.charAt(j + h)) {
                    h++;
                }
                lcp[rankOf[i]] = h;
                if (h > 0) h--;
            } else {
                h = 0;
            }
        }

        int maxLcp = 0;
        for (int v : lcp) {
            maxLcp = Math.max(maxLcp, v);
        }
        System.out.println(maxLcp);
    }
}
