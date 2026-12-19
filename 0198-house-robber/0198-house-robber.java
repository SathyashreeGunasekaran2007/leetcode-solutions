class Solution {
    //Memoization
    int[] nums;
    int[] dp;
    int help(int i){
        if(i == 0){
            return nums[0];
        }
        if(i == 1){//If there are only two houses take the max
            return Math.max(nums[0],nums[1]);
        }
        if(dp[i] != -1){
            return dp[i];
        }
        dp[i] = Math.max(nums[i]+help(i-2), help(i-1));
        return dp[i];
    }
    public int rob(int[] nums) {
        int n = nums.length;
        dp = new int[n];
        Arrays.fill(dp,-1);//If all the nums are 0 the dp considers that we didn't find the answer and loops again and again so we are taking it has -1
        this.nums = nums;
        return help(n-1);
    }
}