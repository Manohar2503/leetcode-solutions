class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        int right = 0;
        while(right < n){
            int index = nums[right] - 1;
            int element = nums[right];

            if(element <= 0 || element > n || element == nums[index]) right++;
            else{
                int temp = nums[index];
                nums[index] = element;
                nums[right] = temp;
            }
        }


        for(int i=0;i<n;i++){
            if(nums[i] != i+1) return i+1;
        }

        return n+1;
    }
}