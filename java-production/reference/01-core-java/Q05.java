import java.io.*;
import java.util.function.Function;

public class Q05 {
    static int doubleIt(int x) { return x * 2; }
    static int square(int x) { return x * x; }
    static int negate(int x) { return -x; }
    static int increment(int x) { return x + 1; }
    static int decrement(int x) { return x - 1; }

    static Function<Integer, Integer> opFor(String name) {
        switch (name) {
            case "DOUBLE": return Q05::doubleIt;
            case "SQUARE": return Q05::square;
            case "NEGATE": return Q05::negate;
            case "INCREMENT": return Q05::increment;
            case "DECREMENT": return Q05::decrement;
            default: throw new IllegalArgumentException(name);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] numParts = br.readLine().trim().split("\\s+");
        int m = Integer.parseInt(br.readLine().trim());
        String[] opNames = br.readLine().trim().split("\\s+");

        Function<Integer, Integer> pipeline = Function.identity();
        for (int i = 0; i < m; i++) {
            pipeline = pipeline.andThen(opFor(opNames[i]));
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int x = Integer.parseInt(numParts[i]);
            if (i > 0) sb.append(' ');
            sb.append(pipeline.apply(x));
        }
        System.out.println(sb);
    }
}
