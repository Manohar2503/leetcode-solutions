class Solution {
    public int climbStairs(int n) {
        if(n == 0 || n == 1) return n;
        int oneStep = 1;
        int twoSteps = 1;

        for(int i=2;i<=n;i++){
            int current = oneStep + twoSteps;
            twoSteps = oneStep;
            oneStep = current;
        }

        return oneStep;
    }
}
/* 

        n = 5

        n = 0  ans = > 0
        n = 1  ans = > 1

        n = 2  ans = > [1 + 1, 2] => 2
        n = 3  ans = > [1+1+1, 1+2, 2+1] => 3
               ans = > from [2, 1] -> 2 + 1 = 3 
*/