import java.util.*;

class Solution {
    public int calculate(String s) {
        int n = s.length();
        Stack<Integer> st = new Stack<>();
        
        int num = 0;
        char sign = '+';  // previous operator
        
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            
            // build number (handles multi-digit)
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }
            
            // if operator OR last character → process previous sign
            if ((!Character.isDigit(ch) && ch != ' ') || i == n - 1) {
                
                if (sign == '+') {
                    st.push(num);
                } 
                else if (sign == '-') {
                    st.push(-num);
                } 
                else if (sign == '*') {
                    st.push(st.pop() * num);
                } 
                else if (sign == '/') {
                    st.push(st.pop() / num);
                }
                
                sign = ch;
                num = 0;
            }
        }
        
        // final result = sum of stack
        int result = 0;
        for (int val : st) {
            result += val;
        }
        
        return result;
    }
}