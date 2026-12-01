class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int left =0;
        int right = n-1;

        while(left < right){
            int mid = left + (right - left)/2;
        
            if(arr[mid] > arr[mid+1]){
                right = mid;
            }
            else left = mid+1;
        }

        return left;
    }
}
/**
        0  1   2  3  4  5  6  7   8 9 
        24 69 100 99 79 78 67 36 26 19
        L            M               R
    
 */