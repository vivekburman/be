import java.io.*;
import java.util.*;

public class Q07 {
    static class Node {
        int key, val;
        Node prev, next;
        Node(int key, int val) { this.key = key; this.val = val; }
    }

    static int capacity;
    static Map<Integer, Node> map = new HashMap<>();
    static Node head = new Node(0, 0);
    static Node tail = new Node(0, 0);

    public static void main(String[] args) throws IOException {
        head.next = tail;
        tail.prev = head;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        capacity = (int) st.nval;
        st.nextToken();
        int q = (int) st.nval;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st.nextToken();
            String op = st.sval;
            if (op.equals("PUT")) {
                st.nextToken();
                int k = (int) st.nval;
                st.nextToken();
                int v = (int) st.nval;
                put(k, v);
            } else {
                st.nextToken();
                int k = (int) st.nval;
                sb.append(get(k)).append('\n');
            }
        }
        System.out.print(sb);
    }

    static int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        remove(node);
        insertFront(node);
        return node.val;
    }

    static void put(int key, int val) {
        Node existing = map.get(key);
        if (existing != null) {
            existing.val = val;
            remove(existing);
            insertFront(existing);
            return;
        }
        if (map.size() == capacity) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
        Node node = new Node(key, val);
        map.put(key, node);
        insertFront(node);
    }

    static void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    static void insertFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
