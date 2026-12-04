class Solution {
    public TreeNode findNearestRightNode(TreeNode root, TreeNode u) {
        if (root == null) {
            return null;
        }

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i=0; i<size; i++) {
                TreeNode popped = q.poll();

                if (popped.val == u.val) {
                    if (i + 1 < size) {
                        return q.peek();
                    }
                    else {
                        return null;
                    }
                }

                if (popped.left != null) {
                    q.offer(popped.left);
                }

                if (popped.right != null) {
                    q.offer(popped.right);
                }
            }
        }

        return null;
    }
}
