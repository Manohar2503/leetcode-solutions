class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int n = nums.length;

        int right =0;
        while(right < n){
            int index = nums[right] -1;
            int element = nums[right];

            if(element == nums[index]) right++;
            else{
                int temp = nums[index];
                nums[index] = element;
                nums[right] = temp;
            }
        }


        List<Integer> result = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(nums[i] != i+1) result.add(nums[i]);
        }
        return result;
    }
}