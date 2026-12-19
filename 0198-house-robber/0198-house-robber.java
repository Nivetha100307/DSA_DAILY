//memoization
class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return solve(n - 1, nums, dp);
    }
    private int solve(int i, int[] nums, int[] dp) {
        if (i == 0)
            return nums[0];
        if (i == 1)
            return Math.max(nums[0], nums[1]);
        if (dp[i] != -1)
            return dp[i];
        dp[i] = Math.max(
                solve(i - 1, nums, dp),
                solve(i - 2, nums, dp) + nums[i]
        );
        return dp[i];
    }
}