class Solution {

    public int func(int idx, int[] arr, int sum ,int  curr, int target, int [][] dp){
        if(idx == -1) return target == curr ? 1 : 0;
        if(dp[idx][sum + curr] != -1) return dp[idx][sum + curr];
        int add = func(idx - 1, arr, sum, curr - arr[idx], target,dp);
        int sub = func(idx - 1 , arr, sum, curr + arr[idx], target, dp);
        dp[idx][sum + curr] = add + sub; 
        return add + sub;
    }

    public int findTargetSumWays(int[] nums, int target) {
        int sum= 0;
        for(int i = 0 ; i < nums.length; i++){
           sum += nums[i];
        } 
        int [][] dp = new int[nums.length][2 * sum + 1];
        for(int[] i : dp)Arrays.fill(i, -1);

        return func(nums.length - 1, nums, sum, 0, target, dp);
    }
}