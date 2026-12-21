class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int prefix = 0;
        int sum =0;

        for(int i=0;i<n;i++){
            prefix += nums[i];

            if(map.containsKey(prefix - k))    sum += map.get(prefix - k);
            map.put(prefix, map.getOrDefault(prefix, 0)+1);
        }

        return sum;
    }
}