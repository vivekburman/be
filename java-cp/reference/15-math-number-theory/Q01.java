import java.io.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        long a = (long) st.nval;
        st.nextToken();
        long b = (long) st.nval;

        long g = gcd(a, b);
        long l = (a / g) * b;
        System.out.println(g + " " + l);
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }
}
