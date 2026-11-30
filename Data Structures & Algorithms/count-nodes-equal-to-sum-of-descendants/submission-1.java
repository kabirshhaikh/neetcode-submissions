/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int equalToDescendants(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int counter = 0;

        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<TreeNode> postorder = new ArrayDeque<>();

        Map<TreeNode, Long> sums = new HashMap<>();

        stack.push(root);

        // Generate reverse traversal order
        while (!stack.isEmpty()) {
            TreeNode curr = stack.pop();

            postorder.push(curr);

            if (curr.left != null) {
                stack.push(curr.left);
            }

            if (curr.right != null) {
                stack.push(curr.right);
            }
        }

        // Process children before their parent
        while (!postorder.isEmpty()) {
            TreeNode curr = postorder.pop();

            long leftTree = sums.getOrDefault(curr.left, 0L);
            long rightTree = sums.getOrDefault(curr.right, 0L);

            long sum = leftTree + rightTree;

            if (sum == curr.val) {
                counter++;
            }

            sums.put(curr, sum + curr.val);
        }

        return counter;
    }
}