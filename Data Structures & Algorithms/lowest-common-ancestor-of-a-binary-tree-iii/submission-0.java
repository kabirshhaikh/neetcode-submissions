/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node parent;
};
*/

class Solution {
    public Node lowestCommonAncestor(Node p, Node q) {
        HashSet<Node> set = new HashSet<>();

        //first traversal on p:
        while (p != null) {
            set.add(p);
            p = p.parent;
        }

        //second traversak on q:
        while (q != null) {
            if (set.contains(q)) {
                return q;
            }

            q = q.parent;
        }

        return null;
    }
}

// so i am gonna use a hashset which will hold all nodes of p.
// i will run a while loop starting from p going all the way up in tree using parent ref.
// at each iteration i will add current node into hashset.
// then i will run an another while loop on q, same strategy travel up tree using parent 
// until we hit null.
// in every iteration we will check if a node already exists in hashset then thats the lca
//tc p traversal : worst case we travel all the nodes O(h)
//tc q trversal : worst case we travel all the nodes O(h)
//space: worst case hashset hold all the nodes so O(h) as the input increases we keep storing more nodes so thats why O(h). adding a node and checking its existence is O(1) constant time.

//so total time complexity: O(h) + O(h) = O(2h) since 2 is constant the final tc is: 
//O(h) where h is the height of the tree
//final space complexity is O(h)

// reutrn that node.

// if we didnt find a node then in the end of function we return null
//   hashset = [1, 3, 5]       


            
//              5
//           /       \
//         3           4
//      /    \ 
//     2      1




