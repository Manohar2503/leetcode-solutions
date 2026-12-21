class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        int i=0;

        while(i < n){
            int index = nums[i] -1;
            if(nums[i] <= 0 || nums[i] == i+1 || nums[index] == nums[i]) i++;
            else{
                int temp = nums[i];
                nums[i] = nums[index];
                nums[index] = temp;
            }
        }

        List<Integer> result = new ArrayList<>();
        for(int j=0;j<n;j++){
            if(nums[j] != j+1) result.add(j+1);
        }

        return result;
    }
}
/**
            0 1 2 3 4 5 6 7
            1 2 3 4 3 2 7 8

 */