import java.io.*;
import java.util.*;

public class Q07 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        double capacity = st.nval;
        double[][] items = new double[n][2];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            items[i][0] = st.nval;
            st.nextToken();
            items[i][1] = st.nval;
        }
        Arrays.sort(items, (a, b) -> Double.compare(b[1] / b[0], a[1] / a[0]));

        double totalValue = 0;
        for (double[] item : items) {
            if (capacity <= 0) break;
            double weight = item[0], value = item[1];
            if (weight <= capacity) {
                totalValue += value;
                capacity -= weight;
            } else {
                totalValue += value * (capacity / weight);
                capacity = 0;
            }
        }
        System.out.printf("%.1f%n", totalValue);
    }
}
