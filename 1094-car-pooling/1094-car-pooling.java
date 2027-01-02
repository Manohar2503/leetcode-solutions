class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int max = 0;
        for(int[] arr: trips){
            max = Math.max(max, arr[2]);
        }

        int[] diff = new int[max+2];
        for(int[] trip: trips){
            int passengers = trip[0];
            int from = trip[1];
            int to = trip[2];

            diff[from] += passengers;
            diff[to] -= passengers;
        }

        for(int i=1;i<=max+1;i++) diff[i] += diff[i-1];

        for(int i=0;i<=max;i++){
            if(diff[i] > capacity) return false;
        }

        return true;
    }
}
/**
     0  1  2  3  4  5  6  7  8    
    [0, 2, 2, 2  2  2]

*/