import java.io.*;

public class Q07 {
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
        Node[] nodes = new Node[n];
        Node head = null, tail = null;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            Node node = new Node((int) st.nval);
            nodes[i] = node;
            if (head == null) head = tail = node;
            else { tail.next = node; tail = node; }
        }
        st.nextToken();
        int pos = (int) st.nval;
        if (pos >= 0) {
            tail.next = nodes[pos];
        }

        Node slow = head, fast = head;
        Node meeting = null;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                meeting = slow;
                break;
            }
        }

        if (meeting != null) {
            Node p1 = head, p2 = meeting;
            while (p1 != p2) {
                p1 = p1.next;
                p2 = p2.next;
            }
            Node cycleStart = p1;
            Node node = cycleStart;
            while (node.next != cycleStart) {
                node = node.next;
            }
            node.next = null;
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
}
