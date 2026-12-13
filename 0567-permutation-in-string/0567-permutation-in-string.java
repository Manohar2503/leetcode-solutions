class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        if(m > n) return false;

        int[] arr1 = new int[26];
        int[] arr2 = new int[26];
        for(char ch: s1.toCharArray()){
            arr1[ch - 'a']++;
        }

        for(int i=0;i<m;i++){
            char c = s2.charAt(i);
            arr2[c - 'a']++;
        }

        if(Arrays.equals(arr1, arr2)) return true;

        for(int i=m;i<n;i++){
            char c1 = s2.charAt(i);
            char prev = s2.charAt(i - m);

            arr2[c1 - 'a']++;
            arr2[prev - 'a']--;

            if(Arrays.equals(arr1, arr2)) return true;
        }
        return false;
    }
}