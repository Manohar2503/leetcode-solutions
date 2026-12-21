class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();
        int max_Area = 0;

        for(int i=0;i<=n;i++){   
            int current = (i<n)?heights[i]:0;
            while(!stack.isEmpty() && heights[stack.peek()] > current){
                int j = stack.pop();
                int height = heights[j];
                int width  = i - ((stack.isEmpty())?-1:stack.peek())-1;

                int area = height * width;
                max_Area = Math.max(max_Area, area);
            }

            stack.push(i);
        }
        
        return max_Area;
    }
}