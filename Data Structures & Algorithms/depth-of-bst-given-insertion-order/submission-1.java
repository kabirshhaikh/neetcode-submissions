// class Solution {
//     class TreeNode {
//         int val;
//         TreeNode left;
//         TreeNode right;

//         TreeNode (int val) {
//             this.val = val;
//             this.left = null;
//             this.right = null;
//         }
//     }
    
//     public int maxDepthBST(int[] order) {
//         if (order.length == 0) {
//             return -1;
//         }

//         TreeNode root = new TreeNode(order[0]);

//         for (int i=1; i<order.length; i++) {
//             TreeNode temp = root;

//             TreeNode curr = new TreeNode(order[i]);

//             while (temp != null) {
//                 if (curr.val < temp.val) {
//                     if (temp.left == null) {
//                         temp.left = curr;
//                         break;
//                     }

//                     temp = temp.left;
//                 }
//                 else {
//                     if (temp.right == null) {
//                         temp.right = curr;
//                         break;
//                     }

//                     temp = temp.right;
//                 }
//             }
            
//         }

//         int dfsResult = dfs(root);

//         return dfsResult;
//     }

//     public int dfs (TreeNode root) {
//         if (root == null) {
//             return 0;
//         }

//         int leftTreeHeight = dfs(root.left);
//         int rightTreeHeight = dfs(root.right);

//         return 1 + Math.max(leftTreeHeight, rightTreeHeight);
//     }
// }

class Solution {
    public int maxDepthBST(int[] order) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        int maxDepth = 0;

        for (int val : order) {
            Integer lower = map.lowerKey(val);
            Integer higher = map.higherKey(val);

            int leftDepth = lower == null ? 0 : map.get(lower);
            int rightDepth = higher == null ? 0 : map.get(higher);

            int depth = 1 + Math.max(leftDepth, rightDepth);

            map.put(val, depth);

            maxDepth = Math.max(maxDepth, depth);
        }

        return maxDepth;
    }
}
