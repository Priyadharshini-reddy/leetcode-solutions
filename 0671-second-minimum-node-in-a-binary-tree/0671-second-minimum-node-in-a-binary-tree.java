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
    int min;
    int second = -1;

    public int findSecondMinimumValue(TreeNode root) {
        min = root.val;
        dfs(root);
        return second;
    }

    void dfs(TreeNode root) {
        if (root == null) return;

        if (root.val > min) {
            if (second == -1 || root.val < second) {
                second = root.val;
            }
        }

        dfs(root.left);
        dfs(root.right);
    }
}