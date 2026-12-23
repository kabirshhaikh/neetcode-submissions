class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode[] nodes) {
        HashSet<TreeNode> set = new HashSet<>();

        for (int i=0; i<nodes.length; i++) {
            set.add(nodes[i]);
        }

        return dfs(root, set);
    }

    public TreeNode dfs (TreeNode root, HashSet<TreeNode> set) {
        //first base case:
        if (root == null) {
            return null;
        }

        //second base case:
        if (set.contains(root)) {
            return root;
        }

        //traverse left and right:
        TreeNode leftTree = dfs(root.left, set);
        TreeNode rightTree = dfs(root.right, set);

        //if both are non null then current root is lca return it:
        if (leftTree != null && rightTree != null) {
            return root;
        }
        //if leftTree is non null and right is null return leftTree:
        else if (leftTree != null && rightTree == null) {
            return leftTree;
        }
        //else if return rightTree
        else if (leftTree == null && rightTree != null) {
            return rightTree;
        }
        else {
            return null;
        }
    }
}

// if treenode array has one element then return that elements thats the LCA.
// so i will use a hashset of type treenode to which will hold all elements of nodes.
// loop over nodes and add them to set.

// then perform dfs on root
// go all the way down until null

// first base case: if root is null return null.
// then traverse left and right
// second base case: if set.contains root and set is not empty then remove current root 
// from set and return root.
// third base case: if set size is 0 then that means we have remove all occurences of nodes from set and the current node where we are standing is lca so retuen current node.

// so lets say for this input: Input: root = [3,5,1,6,2,0,8,null,null,7,4], nodes = [4,7]

// current state of set = [4,7]
// we go down from 3 okay?
// we reach node 2 which has left 7 and right 4.

// we go left 7 then we go left we hit null it returns left and right null to 7.
// then we check if current root presnet in set set =[4,7], yes so remove that and return current root to 2.
// same happens with 4 and 2 gets 


// ohh wait hold on, can i use my dfs functionns return type as HashSet<TreeNode>

// so basically in every step we will check if current node present in treenode set remove it and return the set.

// at any point for eg at 2 we will get empty set then thats means we have looked for all decendent nodes and i am the ancestor so return null node? 

// nah we need to return a node not set