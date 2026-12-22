class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        for(int num: nums) set.add(num);
        int max_result =0;

        for(int num: nums){
            int count =0;
            if(set.contains(num -1)) continue;
            else{
                while(set.contains(num)){
                    set.remove(num);
                    count++;
                    num = num+1;
                }
                max_result = Math.max(max_result, count);
            }
        }

        return max_result;
    }
}