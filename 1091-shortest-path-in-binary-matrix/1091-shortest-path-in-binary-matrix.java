class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        if(row ==0 || col == 0) return -1;
        if(grid[0][0] == 1) return -1;

        Queue<int[]> qu = new LinkedList<>();
        qu.offer(new int[]{0,0,0});
        grid[0][0] =1;
        int[][] adjList = {{0,1}, {1,0}, {-1,0}, {0,-1}, {-1,-1}, {-1,1}, {1,-1}, {1,1}};

        while(!qu.isEmpty()){
            int[] current = qu.poll();
            int r = current[0];
            int c = current[1];
            int value = current[2];

            if(r == row-1 && c == col-1) return value+1;
            for(int[] adj: adjList){
                int nr = r + adj[0];
                int nc = c + adj[1];

                if(nr <0 || nc <0 || nr >= row || nc>= col || grid[nr][nc] == 1) continue;
                grid[nr][nc] = 1;
                qu.offer(new int[]{nr, nc, value+1});
            }    
        }

        return -1;
    }
}