class Solution {
    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int no_of_islands = 0;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j] == '1'){
                    no_of_islands++;
                    bfs(i, j, grid);
                }
            }
        }

        return no_of_islands;
    }

    static void bfs(int r, int c, char[][] grid){
        int row = grid.length;
        int col = grid[0].length;
        
        Queue<int[]> qu = new LinkedList<>();
        qu.offer(new int[]{r, c});
        int[][] adjList = {{1,0}, {0,1}, {-1,0}, {0,-1}};

        while(!qu.isEmpty()){
            int[] current = qu.poll();
            int current_row = current[0];
            int current_col = current[1];

            for(int[] adj: adjList){
                int nr = current_row + adj[0];
                int nc = current_col + adj[1];

                if(nr< 0 || nc <0 || nr>= row || nc>=col || grid[nr][nc] == '0') continue;
                grid[nr][nc] = '0';
                qu.offer(new int[]{nr, nc});
            }
        }

    }

}