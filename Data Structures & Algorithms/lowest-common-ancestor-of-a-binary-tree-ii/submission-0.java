/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    boolean pFound = false;
    boolean qFound = false;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode result = dfs(root, p, q);
        if (pFound && qFound) {
            return result;
        }
        else {
            return null;
        }
    }

    //here i am going to write my dfs function of return type TreeNode:
    public TreeNode dfs (TreeNode root, TreeNode p, TreeNode q) {
        //first base case:
        if (root == null) {
            return null;
        }

        //first traverse both left and right subtree:
        TreeNode leftTree = dfs(root.left, p, q);
        TreeNode rightTree = dfs(root.right, p, q);

        //second base case:
        if (root == p) {
            pFound = true;
            return root;
        } 

        //third base case:
        if (root == q) {
            qFound = true;
            return root;
        }

        if (leftTree != null && rightTree == null) {
            return leftTree;
        }
        else if (rightTree != null && leftTree == null) {
            return rightTree;
        }
        else if (rightTree != null && leftTree != null) {
            return root;
        }
        else {
            return null;
        }
    }
}

//here i will use dfs(depth first search) for traversal, return type of
//functions return type will be TreeNode:
//we traverse all the way down from the root to leaf and beyond.
//if root == null meaning if we have reached all the way to the end 
//then return null. -> this is the first base case.
//traverse left tree and right tree from current position.
//then lets say if we current root during dfs, if we find p then return p 
//and mark pFound as true, if q is found return q and mark qFound.
//if left is not null and right is null return left.
//if right is not null and left is null then return right.
//if both returns some value then current node is lca, return current node.
//in the end when dfs is over it will return a node or null.
//inside this before returning anything we will check, if both targets are
//true then return result of dfs traversal else false, meaning only one target
//or none were found.