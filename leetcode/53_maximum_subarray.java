// https://leetcode.com/problems/maximum-subarray

class Solution {
    public int maxSubArray(int[] nums) {
        int max = nums[0];
        int prev = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = nums[i] + prev;

            prev = Math.max(sum, nums[i]);
            max = Math.max(max, prev);
        }

        return max;
    }
}