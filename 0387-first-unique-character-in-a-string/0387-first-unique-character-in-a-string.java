class Solution {
    public int firstUniqChar(String s) {
        int n = s.length();
        int[] freq = new int[26];
        int[] first_index = new int[26];

        for(int i=0;i<n;i++){
            int index = s.charAt(i) - 'a';
            freq[index]++;
            if(first_index[index] == 0) first_index[index] = i;
        }

        int min_index = n;
        for(int i=0;i<26;i++){
            if(freq[i] == 1) min_index = Math.min(first_index[i], min_index);
        }
        
        return (min_index == n)?-1:min_index;
    }
}