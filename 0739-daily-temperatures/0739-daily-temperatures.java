class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=n-1;i>=0;i--){
            
            while(!st.isEmpty() && temperatures[i] >= temperatures[st.peek()]) st.pop();
            if(!st.isEmpty()) result[i] = st.peek() - i;
            st.push(i);
        }
        return result;
    }
}
/* 
        0  1  2  3  4  5  6  7   8  9  
        89 62 70 58 47 47 46 76 100 70
                        2  1  1  0  0
*/