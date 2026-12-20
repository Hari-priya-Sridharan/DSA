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
    int counter=0;
    int res = 0;
    public int kthSmallest(TreeNode root, int k) {
        TreeNode node = root;
         if(node==null){
            counter++;
        }
        if(node.left!=null)
            kthSmallest(node.left,k);
        counter++;
        if(counter==k){
            res = node.val;
        }
        if(node.right!=null)
            kthSmallest(node.right,k);
        return res;
    }
}