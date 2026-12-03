class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        Integer[][][] dp = new Integer[strs.length][m+1][n+1];
        max_subsets(0, strs.length, strs, m , n, dp);
        return dp[0][m][n];
    }

    static int max_subsets(int index, int N, String[] strs, int m, int n, Integer[][][] dp){
        
        if(index == N) return 0;
        if(dp[index][m][n]!=null) return dp[index][m][n];

        String str = strs[index];
        int zeros = 0;
        int ones =0;

        for(char ch: str.toCharArray()){
            if(ch == '0') zeros++;
            else ones++;
        }

        int take = 0;
        if(m-zeros >=0 && n-ones >=0){
            take = 1 + max_subsets(index+1, N, strs, m-zeros, n-ones, dp);
        }
        int nottake = max_subsets(index+1, N, strs, m, n, dp);

        dp[index][m][n] = Math.max(take, nottake);
        return dp[index][m][n];
    }
}