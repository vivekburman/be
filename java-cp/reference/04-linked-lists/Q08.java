import java.io.*;

public class Q08 {
    static class Node {
        int val;
        Node prev, next;
        Node(int val) { this.val = val; }
    }

    static Node head, tail;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.wordChars('_', '_');

        st.nextToken();
        int n = (int) st.nval;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            pushBack((int) st.nval);
        }

        st.nextToken();
        int q = (int) st.nval;
        for (int i = 0; i < q; i++) {
            st.nextToken();
            String cmd = st.sval;
            if (cmd.equals("PUSH_FRONT")) {
                st.nextToken();
                pushFront((int) st.nval);
            } else if (cmd.equals("PUSH_BACK")) {
                st.nextToken();
                pushBack((int) st.nval);
            } else if (cmd.equals("POP_FRONT")) {
                popFront();
            } else if (cmd.equals("POP_BACK")) {
                popBack();
            }
        }

        StringBuilder sb = new StringBuilder();
        Node node = head;
        boolean first = true;
        while (node != null) {
            if (!first) sb.append(' ');
            sb.append(node.val);
            first = false;
            node = node.next;
        }
        System.out.println(sb);
    }

    private static void pushFront(int v) {
        Node node = new Node(v);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
    }

    private static void pushBack(int v) {
        Node node = new Node(v);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    private static void popFront() {
        if (head == null) return;
        head = head.next;
        if (head != null) head.prev = null;
        else tail = null;
    }

    private static void popBack() {
        if (tail == null) return;
        tail = tail.prev;
        if (tail != null) tail.next = null;
        else head = null;
    }
}
