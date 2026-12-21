class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int i=0;
        while(i < n){
            int pos = nums[i]-1;
            
            if(nums[i]<=0 || nums[i] > n || nums[i]==nums[pos]) i++;
            else{
                int temp = nums[i];
                nums[i] = nums[pos];
                nums[pos] = temp;
            }
        }

        for(int j=0;j<n;j++){
            if(nums[j] != j+1) return j+1;
        }

        return n+1;
    }
}
/**
             0   1  2  3
             1  -1  3  4

*/