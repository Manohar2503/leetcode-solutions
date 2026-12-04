class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for(int num : nums) xor ^= num;

        int setbit = xor & (-xor);
        int leftpart = 0;
        int rightpart = 0;

        for(int num: nums){
            if((num & setbit) == setbit) leftpart ^= num;
            else rightpart ^= num;
        }

        return new int[]{leftpart, rightpart};
    }
}

/**
        
        6 = 1 1 0 


*/