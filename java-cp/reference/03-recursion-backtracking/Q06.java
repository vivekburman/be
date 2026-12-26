import java.io.*;

public class Q06 {
    static char[][] grid;
    static boolean[][] visited;
    static int rows, cols;
    static String word;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] rc = br.readLine().trim().split("\\s+");
        rows = Integer.parseInt(rc[0]);
        cols = Integer.parseInt(rc[1]);
        grid = new char[rows][];
        for (int i = 0; i < rows; i++) {
            grid[i] = br.readLine().toCharArray();
        }
        word = br.readLine().trim();
        visited = new boolean[rows][cols];

        boolean found = false;
        outer:
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(r, c, 0)) {
                    found = true;
                    break outer;
                }
            }
        }
        System.out.println(found ? "YES" : "NO");
    }

    private static boolean dfs(int r, int c, int idx) {
        if (idx == word.length()) return true;
        if (r < 0 || r >= rows || c < 0 || c >= cols) return false;
        if (visited[r][c] || grid[r][c] != word.charAt(idx)) return false;

        visited[r][c] = true;
        boolean found = dfs(r + 1, c, idx + 1) || dfs(r - 1, c, idx + 1)
                || dfs(r, c + 1, idx + 1) || dfs(r, c - 1, idx + 1);
        visited[r][c] = false;
        return found;
    }
}
