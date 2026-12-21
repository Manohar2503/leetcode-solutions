class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            int x = nums[i];
            if(map.containsKey(target - x)) return new int[]{map.get(target - x), i};
            else map.put(x, i);
        }

        return new int[]{-1,-1};
    }
}

/* 

        x + y = z
        
        formula = y = z - x;

*/