/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/


//step 1:
//run dfs and create a clone of each node and store in the hashmap.
//after step one the map will look like this:
// [
//     1 -> 2
//     2 -> 1,3
//     3 -> 2
// ]


class Solution {
    public Node cloneGraph(Node node) {
        //edge case: 
        if (node == null) {
            return null;
        }

        HashMap<Node, Node> map = new HashMap<>();
        //step one create clone of node and store it in hashmap:
        dfs(node, map);

        //step two: create neighbours:

        for (Map.Entry<Node, Node> m : map.entrySet()) {
            Node original = m.getKey();
            Node copy = m.getValue();

            List<Node> originalNeighbours = original.neighbors;

            List<Node> copyNeighbours = new ArrayList<>();

            //now loop over originalNeighbours:
            for (int i=0; i<originalNeighbours.size(); i++) {
                Node currNeighbour = originalNeighbours.get(i);

                //now grab copy value of currNeighbour from map:
                Node currCopyNeighbour = map.get(currNeighbour);

                 //update list:
                 copyNeighbours.add(currCopyNeighbour);
            }

            //now update the copy node:
            copy.neighbors = copyNeighbours;
        }


        //at this point we would have our deep copy ready.
        //so from map grab the value of input node and return it.

        return map.get(node);
    }


    public void dfs (Node node, HashMap<Node, Node> map) {
        //first base case: if map contains current node return:
        if (map.containsKey(node)) {
            return;
        }

        //otherwise create a copy of node:
        Node copy = new Node(node.val);

        //add the node and copy in map:
        map.put(node, copy);

        //grab neighbours:
        List<Node> neigh = node.neighbors;

        //loop over neigh and call dfs:
        for (int i=0; i<neigh.size(); i++) {
            Node curr = neigh.get(i);
            dfs(curr, map);
        }

        //when the for loop is over we have explored all the neighbours of this currnet node and would have created their copies.
        //no need to return anything because return type of function is void, it will automatically return back to its calling function from the stack of recursion.
    }
}