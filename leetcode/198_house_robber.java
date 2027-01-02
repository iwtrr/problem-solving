// https://leetcode.com/problems/house-robber

class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length + 2];

        dp[1] = nums[0];
        dp[2] = nums.length > 1 ? nums[1] : 0;

        for (int i = 3; i <= nums.length; i++) {
            dp[i] = Math.max(dp[i - 2], dp[i - 3]) + nums[i - 1];
        }

        return Math.max(dp[nums.length - 1], dp[nums.length]);
    }
}