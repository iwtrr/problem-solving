// https://leetcode.com/problems/decode-ways

class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = isValid(s.substring(0, 1)) ? 1 : 0;

        for (int i = 2; i <= n; i++) {
            if (isValid(s.substring(i - 1, i))) {
                dp[i] += dp[i - 1];
            }

            if (isValid(s.substring(i - 2, i))) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }

    private boolean isValid(String digits) {
        return digits.charAt(0) != '0' && Integer.parseInt(digits) <= 26;
    }
}