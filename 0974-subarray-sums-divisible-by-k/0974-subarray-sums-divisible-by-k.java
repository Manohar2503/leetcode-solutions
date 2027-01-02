class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int result = 0;
        Map<Integer, Integer> map = new HashMap<>();
        int prefix = 0;
        map.put(0, 1);

        for(int num: nums){
            prefix += num;
            int position = (prefix % k+k)%k;
            if(map.containsKey(position)) result += map.get(position);
            map.put(position, map.getOrDefault(position, 0)+1);
        }

        return result;
    }
}