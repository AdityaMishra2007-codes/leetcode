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
    int sum=0;
    int mdepth=0;
    public int deepestLeavesSum(TreeNode root) {
        help(root,0);
        return sum;
}
    public void help(TreeNode root , int depth){
        if(root==null){return;}
        if(root.left == null && root.right == null){
            if(depth>mdepth){
                mdepth=depth;
                sum=root.val;
            }
            else if(depth==mdepth){
                sum+=root.val;
            }
        }
        help(root.left,depth+1);
        help(root.right,depth+1);
    }
}