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
    
    static class Node{
        TreeNode node;
        int level;

        Node(TreeNode node, int level){
            this.node = node;
            this.level = level;
        }
    }

    public List<Integer> rightSideView(TreeNode root) {
        int level = 0;
        Deque<Node> dq = new ArrayDeque<>();
        dq.offer(new Node(root, 1));
        List<Integer> result = new ArrayList<>();
        if(root == null) return result;
        
        while(!dq.isEmpty()){
            Node current = dq.pollFirst();
            TreeNode currentNode = current.node;
            int currentlevel = current.level;

            if(currentlevel > level){
                level = currentlevel;
                result.add(currentNode.val);
            }

            if(currentNode.right!=null) dq.offerLast(new Node(currentNode.right, currentlevel+1));
            if(currentNode.left!=null) dq.offerLast(new Node(currentNode.left, currentlevel+1));
        }

        return result;
    }
}