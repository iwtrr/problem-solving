// https://school.programmers.co.kr/learn/courses/30/lessons/42898

class Solution {
    public int solution(int m, int n, int[][] puddles) {
        int[][] dp = new int[m + 1][n + 1];

        for (int[] puddle : puddles) {
            dp[puddle[0]][puddle[1]] = -1;
        }

        dp[1][1] = 1;

        for (int x = 1; x <= m; x++) {
            for (int y = 1; y <= n; y++) {
                if (dp[x][y] == -1) {
                    continue;
                }

                dp[x][y] += Math.max(dp[x - 1][y], 0) + Math.max(dp[x][y - 1], 0);
                dp[x][y] %= 1_000_000_007L;
            }
        }

        return dp[m][n];
    }
}