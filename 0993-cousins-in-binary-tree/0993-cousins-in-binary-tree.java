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
    TreeNode xparent, yparent;
    int xdepth, ydepth;
    public boolean isCousins(TreeNode root, int x, int y) {
        if(root == null) return false;
        xparent = null; 
        yparent = null;
        xdepth = 0;
        ydepth =0;

        depth(0, root, root, x, y); 
        if(xparent == yparent || xdepth != ydepth) return false;
        return true;
    }

    private void depth(int depth, TreeNode parent, TreeNode root, int x, int y){
        if(root == null) return;
        if(root.val == x){
            xparent = parent;
            xdepth = depth; 
        }
        if(root.val == y){
            yparent = parent;
            ydepth = depth;
        }

        depth(depth+1, root, root.left, x, y);
        depth(depth+1, root, root.right, x, y);
    }
}
