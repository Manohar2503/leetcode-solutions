class Solution {
    public boolean isPerfectSquare(int num) {
        if(num == 0 || num == 1) return true;
        long left = 1;
        long right = num;

        while(left <= right){
            long mid = left + (right - left)/2;
            long val = mid * mid;
            if(val == num) return true;
            else if(val < num) left = mid +1;
            else right = mid -1; 
        }

        return false;
    }
}