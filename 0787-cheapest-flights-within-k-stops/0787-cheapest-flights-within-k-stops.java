class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adjList = new ArrayList<>();
        for(int i=0;i<n;i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] flight: flights){
            int u = flight[0];
            int v = flight[1];
            int w = flight[2];

            adjList.get(u).add(new int[]{v, w});
        }

        Queue<int[]> qu = new LinkedList<>();
        qu.offer(new int[]{src, 0, 0});
        int[] result = new int[n];
        for(int i=0;i<n;i++) result[i] = Integer.MAX_VALUE;
        result[src] = 0;

        while(!qu.isEmpty()){
            int[] current = qu.poll();
            int u = current[0];
            int w = current[1];
            int nk = current[2];

            if(nk > k) continue;

            for(int[] next : adjList.get(u)){
                int v = next[0];
                int nw = w + next[1];

                if(result[v] > nw){
                    result[v] = nw;
                    qu.offer(new int[]{v, nw, nk+1});
                }
            }
        }

        return (result[dst] == Integer.MAX_VALUE)?-1:result[dst];
    }
}