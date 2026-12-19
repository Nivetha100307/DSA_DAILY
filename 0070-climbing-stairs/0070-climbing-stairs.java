class Solution {

    public int climbStairs(int n) {
        int[] dp = new int[n];
        return solve(n, dp);
    }
    private int solve(int n, int[] dp) {
        if (n <= 3)
            return n;
        if (dp[n-1] != 0)
            return dp[n-1];
        dp[n-1] = solve(n - 1, dp) + solve(n - 2, dp);
        return dp[n-1];
    }
}