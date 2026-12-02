/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<Node> qu = new LinkedList<>();
        if(root == null) return result;
        qu.offer(root);

        while(!qu.isEmpty()){
            int size = qu.size();

            List<Integer> list = new ArrayList<>();
            for(int i=0;i<size;i++){
                Node node = qu.poll();
                list.add(node.val);
                for(Node n: node.children) qu.offer(n);
            }

            result.add(list);
        }        

        return result;
    }
}