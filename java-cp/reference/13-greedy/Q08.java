import java.io.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        int[] gas = new int[n], cost = new int[n];
        for (int i = 0; i < n; i++) {
            st.nextToken();
            gas[i] = (int) st.nval;
        }
        for (int i = 0; i < n; i++) {
            st.nextToken();
            cost[i] = (int) st.nval;
        }

        long totalGas = 0, totalCost = 0;
        for (int i = 0; i < n; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
        }
        if (totalGas < totalCost) {
            System.out.println(-1);
            return;
        }

        int start = 0;
        long tank = 0;
        for (int i = 0; i < n; i++) {
            tank += gas[i] - cost[i];
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        System.out.println(start);
    }
}
