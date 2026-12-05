class Solution {
    public boolean isPalindrome(String s) {
        String[] strs = s.split(" ");
        StringBuilder sb = new StringBuilder();

        for(String str: strs){
            for(char ch: str.toCharArray()){
                if(Character.isLetterOrDigit(ch)){
                    sb.append(Character.toLowerCase(ch));
                }
            }
        }

        int left =0;
        int right = sb.length()-1;

        while(left < right){
            if(sb.charAt(left) != sb.charAt(right)) return false;
            left++;
            right--;
        }

        return true;
    }
}