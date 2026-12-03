class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        if(n == 2) return Math.max(nums[0], nums[1]);

        int prev = nums[0];
        int prevnext = 0;

        for(int i=1;i<n;i++){
            int current = nums[i] + prevnext;
            prevnext = prev;
            prev = Math.max(prev, current);
        }

        return prev;
    }
}

/*  
    N  P  C
    0  1  2

*/