import java.io.*;

public class Q04 {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        Node head = null, tail = null;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            Node node = new Node((int) st.nval);
            if (head == null) head = tail = node;
            else { tail.next = node; tail = node; }
        }
        st.nextToken();
        int k = (int) st.nval;

        Node dummy = new Node(0);
        dummy.next = head;
        Node fast = dummy, slow = dummy;
        for (int i = 0; i < k; i++) {
            fast = fast.next;
        }
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        head = dummy.next;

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
}
