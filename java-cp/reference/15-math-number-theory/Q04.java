import java.io.*;

public class Q04 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        long n = (long) st.nval;

        boolean isPrime;
        if (n < 2) {
            isPrime = false;
        } else {
            isPrime = true;
            for (long i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        System.out.println(isPrime ? "YES" : "NO");
    }
}
