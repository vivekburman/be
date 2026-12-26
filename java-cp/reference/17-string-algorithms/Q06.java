import java.io.*;
import java.util.*;

public class Q06 {
    static final long BASE = 131;
    static final long MOD = 1_000_000_007L;
    static String s;
    static int n;
    static long[] prefixHash, power;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        s = br.readLine().trim();
        n = s.length();

        prefixHash = new long[n + 1];
        power = new long[n + 1];
        power[0] = 1;
        for (int i = 0; i < n; i++) {
            prefixHash[i + 1] = (prefixHash[i] * BASE + s.charAt(i)) % MOD;
            power[i + 1] = (power[i] * BASE) % MOD;
        }

        int lo = 0, hi = n - 1, ans = 0;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (mid == 0 || hasRepeat(mid)) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        System.out.println(ans);
    }

    static long getHash(int l, int r) {
        return (prefixHash[r + 1] - prefixHash[l] * power[r - l + 1] % MOD + MOD) % MOD;
    }

    static boolean hasRepeat(int len) {
        Map<Long, List<Integer>> seen = new HashMap<>();
        for (int i = 0; i + len <= n; i++) {
            long h = getHash(i, i + len - 1);
            List<Integer> positions = seen.get(h);
            if (positions != null) {
                for (int p : positions) {
                    if (s.regionMatches(p, s, i, len)) {
                        return true;
                    }
                }
            }
            seen.computeIfAbsent(h, k -> new ArrayList<>()).add(i);
        }
        return false;
    }
}
