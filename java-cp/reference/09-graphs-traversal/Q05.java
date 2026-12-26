import java.io.*;

public class Q05 {
    static char[][] grid;
    static int rows, cols;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] rc = br.readLine().trim().split("\\s+");
        rows = Integer.parseInt(rc[0]);
        cols = Integer.parseInt(rc[1]);
        grid = new char[rows][];
        for (int i = 0; i < rows; i++) {
            grid[i] = br.readLine().toCharArray();
        }

        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    flood(r, c);
                }
            }
        }
        System.out.println(count);
    }

    static void flood(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] != '1') return;
        grid[r][c] = '0';
        flood(r + 1, c);
        flood(r - 1, c);
        flood(r, c + 1);
        flood(r, c - 1);
    }
}
