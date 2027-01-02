import java.util.Arrays;

class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        return countAtMost(nums, upper) - countAtMost(nums, lower - 1);
    }

    private long countAtMost(int[] nums, int target) {
        long count = 0;
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            if ((long) nums[left] + nums[right] <= target) {
                // Every index from left+1 to right forms a valid pair with left
                count += (right - left);
                left++;
            } else {
                right--;
            }
        }
        return count;
    }
}