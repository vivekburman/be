import java.io.*;

public class Q01 {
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
            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }

        Node prev = null, curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;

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
