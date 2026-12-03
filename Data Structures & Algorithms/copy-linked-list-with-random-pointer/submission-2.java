/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node res = head;
        Map<Node, Node> nodes = new HashMap();

        Node prev = null;
        while (head != null) {
            Node nn = new Node(head.val);
            if (prev != null) {
                prev.next = nn;
            } else {
                res = nn;
            }

            nn.random = head.random;

            nodes.put(head, nn);

            prev = nn;
            head = head.next;
        }

        head = res;
        while (head != null) {
            head.random = nodes.get(head.random);
            head = head.next;
        }

        return res;
    }
}
