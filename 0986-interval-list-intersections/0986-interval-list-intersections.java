class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> result = new ArrayList<>();
        Arrays.sort(firstList, (a, b) -> a[0] - b[0]);
        Arrays.sort(secondList, (a, b) -> a[0] - b[0]);

        int n = firstList.length;
        int m = secondList.length;

        int i=0;
        int j=0;

        while(i < n && j < m){
            int[] first = firstList[i];
            int[] second = secondList[j];

            if(first[0] <= second[1] && second[0] <= first[1]){
                int p1 = Math.max(first[0], second[0]);
                int p2 = Math.min(first[1], second[1]);

                result.add(new int[]{p1, p2});
            }

            if(first[1] < second[1]) i++;
            else j++;

        }

        return result.toArray(new int[0][]);
    }
}

/*  
                             i 
        [0, 2], [5, 10], [13, 23], [24, 25]
                   j
        [1, 5], [8, 12], [15, 24], [25, 26]


*/