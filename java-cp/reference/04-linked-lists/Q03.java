import java.io.*;

public class Q03 {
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
        boolean hasCycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                hasCycle = true;
                break;
            }
        }
        System.out.println(hasCycle ? "YES" : "NO");
    }
}
