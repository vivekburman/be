import java.io.*;
import java.util.*;

public class Q08 {
    static final long MOD = 1_000_000_007L;
    static Map<Long, Long> memo = new HashMap<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int r = (int) st.nval;
        System.out.println(choose(n, r));
    }

    private static long choose(int n, int r) {
        if (r == 0 || r == n) return 1;
        long key = (long) n * 2000 + r;
        Long cached = memo.get(key);
        if (cached != null) return cached;
        long result = (choose(n - 1, r - 1) + choose(n - 1, r)) % MOD;
        memo.put(key, result);
        return result;
    }
}
