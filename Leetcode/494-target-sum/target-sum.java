
class Solution {

    public int func(int idx, int[] arr, int sum, int curr,
                    int target, int[][] dp) {

        // Base case: All elements have been assigned a sign.
        // Check whether the current expression equals the target.
        if (idx == -1) {
            return target == curr ? 1 : 0;
        }

        // Check if the result for the current state is already computed.
        // sum is the fixed offset used to handle negative curr values.
        if (dp[idx][sum + curr] != -1) {
            return dp[idx][sum + curr];
        }

        // Option 1: Assign '+' to the current element.
        // Since we are traversing backwards, subtract it from curr.
        int add = func(idx - 1, arr, sum,
                       curr - arr[idx], target, dp);

        // Option 2: Assign '-' to the current element.
        // Since we are traversing backwards, add it to curr.
        int sub = func(idx - 1, arr, sum,
                       curr + arr[idx], target, dp);

        // Store the total number of valid expressions.
        return dp[idx][sum + curr] = add + sub;
    }

    public int findTargetSumWays(int[] nums, int target) {

        int sum = 0;

        // Calculate the total sum of all array elements.
        // This determines the possible range of expression sums:
        // [-sum, +sum].
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        // If target is outside the possible range, no solution exists.
        if (Math.abs(target) > sum) {
            return 0;
        }

        // DP dimensions:
        // Rows    = number of elements (indices).
        // Columns = 2 * sum + 1 (handles negative and positive sums).
        int[][] dp = new int[nums.length][2 * sum + 1];

        // Initialize with -1 to indicate uncomputed states.
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Start from the last index with an initial expression sum of 0.
        return func(nums.length - 1, nums, sum, 0, target, dp);
    }
}
