class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int prefix = 0;
        int max_len =0;

        for(int i=0;i<nums.length;i++){
            prefix += (nums[i] == 0)?-1:1;
            if(map.containsKey(prefix)) max_len = Math.max(max_len, i - map.get(prefix));
            else map.put(prefix, i);
        }

        return max_len;
    }
}