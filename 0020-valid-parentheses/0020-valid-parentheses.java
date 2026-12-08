class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
    
         for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()) return false;

                char prev = stack.pop();
                if( !((ch == ')' && prev == '(') ||
                    (ch == '}' && prev == '{') ||
                    (ch == ']' && prev == '[')))
                return false;
            }
         }

         return stack.isEmpty();
    }
}