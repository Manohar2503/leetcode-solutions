class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        // if(firstList.length < secondList.length)
        //     return intervalIntersection(secondList, firstList);
        
        List<int[]> resList = new ArrayList<>();
        int i = 0, j = 0;
        int m = firstList.length, n = secondList.length;
        
        while (i < m && j < n) {
            int start = Math.max(firstList[i][0], secondList[j][0]);
            int end = Math.min(firstList[i][1], secondList[j][1]);
            
            if (start <= end) {
                resList.add(new int[] {start, end});
            }
            if (firstList[i][1] > secondList[j][1]) {
                j++;
            } else
                i++;
        }

        return resList.toArray(new int[resList.size()][]);
    }
}