class Solution {
    public int searchInsert(int[] nums, int target) {
        int left =0;
        int right = nums.length-1;

        while(left <= right){
            int mid = left + (right - left)/2;
            if(nums[mid] == target) return mid;
            if(nums[mid] < target) left = mid+1;
            else right = mid-1;
        }

        return left;
    }
}

/*
    0  1   2   3
    1  3   5   6    tar = 2

    mid = 1
    3 > 2

    left = 0 
    right = 1

    mid = 0
    1 < 2

    left = 1
    right = 1

    return left;
*/