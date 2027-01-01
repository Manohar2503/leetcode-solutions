class Solution {
    public int majorityElement(int[] nums) {
        int majority_element = nums[0];
        int count = 1;
        int n = nums.length;

        for(int i=1;i<n;i++){
            int val = nums[i];
            if(count == 0) {
                majority_element = val;
                count++;
            }
            else if(majority_element != val) count--;
            else count++;
        }

        return majority_element;

    }
}