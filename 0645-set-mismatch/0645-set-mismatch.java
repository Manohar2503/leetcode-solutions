class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;

        int right =0;
        while(right < n){
            int correct_pos = nums[right] -1;

            if(nums[correct_pos] != nums[right]){
                int temp = nums[right];
                nums[right] = nums[correct_pos];
                nums[correct_pos] = temp;
            }
            else right++;
        }

        for(int i=0;i<n;i++){
            if(nums[i] != i+1) {
                return new int[]{nums[i], i+1};
            }
        }

        return new int[]{};
    }
}