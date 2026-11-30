class Solution {
    static int[] parent;
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        parent = new int[n];

        for(int i=0;i<n;i++) parent[i] = i;
        int provinces = n;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(isConnected[i][j] == 1 && find(i) != find(j)){
                    parent[find(i)] = find(j);
                    provinces--;
                }
            }
        }    
        return provinces;
    }

    static int find(int u){
        if(parent[u] == u) return u;
        return parent[u] = find(parent[u]);
    }
}