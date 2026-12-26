import java.io.*;
import java.util.*;

public class Q06 {
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    static TrieNode root = new TrieNode();
    static char[][] grid;
    static int rows, cols;
    static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] rc = br.readLine().trim().split("\\s+");
        rows = Integer.parseInt(rc[0]);
        cols = Integer.parseInt(rc[1]);
        grid = new char[rows][];
        for (int i = 0; i < rows; i++) {
            grid[i] = br.readLine().toCharArray();
        }
        int n = Integer.parseInt(br.readLine().trim());
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = br.readLine().trim();
            insert(words[i]);
        }

        Set<String> found = new HashSet<>();
        visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                dfs(r, c, root, found);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(w).append(' ').append(found.contains(w) ? "FOUND" : "NOT_FOUND").append('\n');
        }
        System.out.print(sb);
    }

    static void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new TrieNode();
            }
            node = node.children[idx];
        }
        node.word = word;
    }

    static void dfs(int r, int c, TrieNode node, Set<String> found) {
        if (r < 0 || r >= rows || c < 0 || c >= cols || visited[r][c]) return;
        char ch = grid[r][c];
        TrieNode next = node.children[ch - 'a'];
        if (next == null) return;
        if (next.word != null) {
            found.add(next.word);
        }
        visited[r][c] = true;
        dfs(r + 1, c, next, found);
        dfs(r - 1, c, next, found);
        dfs(r, c + 1, next, found);
        dfs(r, c - 1, next, found);
        visited[r][c] = false;
    }
}
