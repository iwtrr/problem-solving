// https://leetcode.com/problems/koko-eating-bananas

class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;

        for (int pile : piles) {
            max = Math.max(max, pile);
        }

        int left = 1;
        int right = max;

        while (left < right) {
            int k = (left + right) / 2;
            long total = 0;

            for (int pile : piles) {
                total += (pile + k - 1) / k;
            }

            if (total <= h) {
                right = k;
            } else {
                left = k + 1;
            }
        }

        return left;
    }
}