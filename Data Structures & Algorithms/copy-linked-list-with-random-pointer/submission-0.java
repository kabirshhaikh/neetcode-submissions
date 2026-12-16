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
        // here key is original node and value is new node
        HashMap<Node, Node> map = new HashMap<>();

        Node temp = head;

        while (temp != null) {
            Node newNode = new Node(temp.val);
            map.put(temp, newNode);
            temp = temp.next;
        }

        temp = head;
        // Node dummy = new Node(-1);
        // Node dummyTemp = dummy;

        while (temp != null) {
            Node copiedNode = map.getOrDefault(temp, null);
            Node nextNode = map.getOrDefault(temp.next, null);
            Node randomNode = map.getOrDefault(temp.random, null);

            copiedNode.next = nextNode;
            copiedNode.random = randomNode;

            // dummyTemp.next = copiedNode;
            // dummyTemp = dummyTemp.next;

            temp = temp.next;
        }

        return map.get(head);
    }
}

// {
//     3A -> 3
//     7B -> 7
//     4C -> 4
//     5D -> 5
// }

// 3 -> 7 -> 4 -> 5 -> null
