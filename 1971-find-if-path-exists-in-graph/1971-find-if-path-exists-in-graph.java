class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        List<Integer>[] adjList = new ArrayList[n];

        for(int i = 0; i < n; i++){
            adjList[i] = new ArrayList<>();
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adjList[u].add(v);
            adjList[v].add(u);
        }

        return dfs(source, destination, adjList, new HashSet<>());
    }

    static boolean dfs(int src, int des,
                       List<Integer>[] adjList, Set<Integer> set){

        if(src == des) return true;

        if(set.contains(src)) return false;

        set.add(src);

        for(int node : adjList[src]){
            if(dfs(node, des, adjList, set)){
                return true;
            }
        }

        return false;
    }
}