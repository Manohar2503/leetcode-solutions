class Solution {
    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;

        // 1. Find the longest non-decreasing prefix: arr[0..left]
        int left = 0;
        while (left + 1 < n && arr[left] <= arr[left + 1]) {
            left++;
        }
        // If the entire array is already sorted
        if (left == n - 1) return 0;

        // 2. Find the longest non-decreasing suffix: arr[right..n-1]
        int right = n - 1;
        while (right > 0 && arr[right - 1] <= arr[right]) {
            right--;
        }

        // Baseline options: remove everything after 'left', or everything before 'right'
        int result = Math.min(n - left - 1, right);

        // 3. Try merging prefix [0..i] with suffix [j..n-1]
        int i = 0, j = right;
        while (i <= left && j < n) {
            if (arr[i] <= arr[j]) {
                // Valid merge: we remove elements strictly between i and j
                result = Math.min(result, j - i - 1);
                i++;
            } else {
                // arr[j] is too small, move j forward to find a larger element
                j++;
            }
        }

        return result;
    }
}