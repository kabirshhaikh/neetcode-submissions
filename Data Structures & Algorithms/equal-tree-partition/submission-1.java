class Solution {
    public boolean checkEqualTree(TreeNode root) {
        if (root == null) {
            return false;
        }

        HashSet<Long> set = new HashSet<>();
        HashMap<TreeNode, Long> map = new HashMap<>();

        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<TreeNode> postorder = new ArrayDeque<>();

        stack.push(root);

        // Generate reverse postorder traversal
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

        // Process children before their parents
        while (!postorder.isEmpty()) {
            TreeNode curr = postorder.pop();

            long leftSum = map.getOrDefault(curr.left, 0L);
            long rightSum = map.getOrDefault(curr.right, 0L);

            long sum = leftSum + rightSum + curr.val;

            map.put(curr, sum);

            // Exclude the entire tree's sum
            if (curr != root) {
                set.add(sum);
            }
        }

        long totalSum = map.get(root);

        if (totalSum % 2 != 0) {
            return false;
        }

        return set.contains(totalSum / 2);
    }
}