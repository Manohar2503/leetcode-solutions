class Solution {
    public int longestSubarray(int[] nums, int limit) {

        int n = nums.length;
        Deque<Integer> smaller = new ArrayDeque<>(); 
        Deque<Integer> larger = new ArrayDeque<>();  
        
        int left = 0;
        int result = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i];

            while (!smaller.isEmpty() && nums[smaller.peekLast()] >= val) {
                smaller.pollLast();
            }

            smaller.offerLast(i);
            while (!larger.isEmpty() && nums[larger.peekLast()] <= val) {
                larger.pollLast();
            }

            larger.offerLast(i);
            while (nums[larger.peekFirst()] - nums[smaller.peekFirst()] > limit) {
                left++;
                if (smaller.peekFirst() < left) {
                    smaller.pollFirst();
                }
                if (larger.peekFirst() < left) {
                    larger.pollFirst();
                }
            }

            result = Math.max(result, i - left + 1);
        }

        return result;
    }
}
