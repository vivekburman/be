import java.io.*;
import java.util.*;

public class Q03 {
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

        Deque<Node> stack = new ArrayDeque<>();
        LinkedList<Integer> result = new LinkedList<>();
        if (root != null) stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            result.addFirst(node.val);
            if (node.left != null) stack.push(node.left);
            if (node.right != null) stack.push(node.right);
        }

        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (int v : result) {
            if (!first) sb.append(' ');
            sb.append(v);
            first = false;
        }
        System.out.println(sb);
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
