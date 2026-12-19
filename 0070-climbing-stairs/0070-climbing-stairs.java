class Solution {
    int[] dp;
    public int climbStairs(int n) {
        //Tabulation
        if(n <= 2){ // If n = 1 directly return 1 as if n = 1 the dp array size is 2 there is not second index but we are assigning dp[2] = 2
            return n;
        }
        dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;
        for(int i = 3; i <= n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
}