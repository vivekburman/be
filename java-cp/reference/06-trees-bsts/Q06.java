import java.io.*;
import java.util.*;

public class Q06 {
    static class Node {
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int m = Integer.parseInt(br.readLine().trim());
        String[] tokens = m == 0 ? new String[0] : br.readLine().trim().split("\\s+");
        Node root = buildTree(tokens);
        System.out.println(isValid(root, null, null) ? "YES" : "NO");
    }

    static boolean isValid(Node node, Long min, Long max) {
        if (node == null) return true;
        if (min != null && node.val <= min) return false;
        if (max != null && node.val >= max) return false;
        return isValid(node.left, min, (long) node.val) && isValid(node.right, (long) node.val, max);
    }

    static Node buildTree(String[] tokens) {
        if (tokens.length == 0 || tokens[0].equals("null")) return null;
        Node root = new Node(Integer.parseInt(tokens[0]));
        Deque<Node> queue = new ArrayDeque<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < tokens.length) {
            Node node = queue.poll();
            if (i < tokens.length) {
                String leftTok = tokens[i++];
                if (!leftTok.equals("null")) {
                    node.left = new Node(Integer.parseInt(leftTok));
                    queue.offer(node.left);
                }
            }
            if (i < tokens.length) {
                String rightTok = tokens[i++];
                if (!rightTok.equals("null")) {
                    node.right = new Node(Integer.parseInt(rightTok));
                    queue.offer(node.right);
                }
            }
        }
        return root;
    }
}
