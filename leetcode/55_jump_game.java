// https://leetcode.com/problems/jump-game

class Solution {
    public boolean canJump(int[] nums) {
        boolean[] possible = new boolean[nums.length];

        possible[0] = true;

        for (int i = 0; i < nums.length; i++) {
            if (!possible[i]) {
                continue;
            }

            for (int j = 1; j <= nums[i]; j++) {
                possible[Math.min(i + j, nums.length - 1)] = true;
            }

            if (possible[nums.length - 1]) {
                return true;
            }
        }

        return false;
    }
}