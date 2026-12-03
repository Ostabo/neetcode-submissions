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
        List<Node[]> revisit = new LinkedList();

        Node prev = null;
        while (head != null) {
            Node nn = new Node(head.val);
            if (prev != null) {
                prev.next = nn;
            } else {
                res = nn;
            }

            if (nodes.containsKey(head.random)) {
                nn.random = nodes.get(head.random);
            } else {
                revisit.add(new Node[]{nn, head});
            }

            nodes.put(head, nn);

            prev = nn;
            head = head.next;
        }

        for (Node[] n : revisit) {
            n[0].random = nodes.get(n[1].random);
        }

        return res;
    }
}
