import java.io.*;

public class Q06 {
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

        head = reverseKGroup(head, k);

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

    private static Node reverseKGroup(Node head, int k) {
        Node node = head;
        int count = 0;
        while (node != null && count < k) {
            node = node.next;
            count++;
        }
        if (count < k) {
            return head;
        }

        Node prev = reverseKGroup(node, k);
        Node curr = head;
        for (int i = 0; i < k; i++) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
