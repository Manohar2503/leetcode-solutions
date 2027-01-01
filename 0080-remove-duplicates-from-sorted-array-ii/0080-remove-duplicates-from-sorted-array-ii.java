class Solution {
    public int removeDuplicates(int[] nums) {
        int length = nums.length;
        int left =0;
        int right = 1;
        int count = 1;

        while(right < length){
            if(nums[left] == nums[right] && count < 2){
                left++;
                nums[left] = nums[right];
                count++;
            }
            else if(nums[left] != nums[right]){
                left++;
                nums[left] = nums[right];
                count=1;
            }
            right++;
        }
        return left+1;
    }
}

/** 
    count = 0
              L
        0 1 2 3 4 5 6 7 8
        0 0 1 1 1 1 2 3 3
                  R

 */