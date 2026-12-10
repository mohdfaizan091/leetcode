/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;920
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
    int ans;
    public void rangeSum(TreeNode root , int low , int high) {
        if(root == null) return;
        
        if(root.val >= low && root.val <= high) {
            ans += root.val;
            rangeSum(root.left , low , high);
            rangeSum(root.right , low , high);
        } else if(root.val < low) {
            rangeSum(root.right , low , high);
        } else if(root.val > high) {
            rangeSum(root.left , low , high);
        }
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        ans = 0;
        rangeSum(root , low , high);
        return ans;
    }
}