/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return head;
        }
        Node temp = head, last = null;
        Stack<Node> st = new Stack<>();
        while (temp != null) {
            if (temp.child != null) {
                if (temp.next != null)
                    st.push(temp.next);
                temp.next = temp.child;
                temp.next.prev = temp;
                temp.child = null;
            }
            last = temp;
            temp = temp.next;
        }
        while (!st.isEmpty()) {
            Node node = st.peek();
            st.pop();
            last.next = node;
            node.prev = last;
            while (last.next != null) {
                last = last.next;
            }
        }
        return head;
    }
}