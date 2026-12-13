// https://school.programmers.co.kr/learn/courses/30/lessons/12905

class Solution
{
    public int solution(int [][]board)
    {
        int[][] lengths = new int[board.length + 1][board[0].length + 1];

        int maxLength = 0;

        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[0].length; x++) {
                if (board[y][x] == 1) {
                    lengths[y + 1][x + 1] = Math.min(lengths[y][x], Math.min(lengths[y + 1][x], lengths[y][x + 1])) + 1;
                }
                maxLength = Math.max(maxLength, lengths[y + 1][x + 1]);
            }
        }

        return maxLength * maxLength;
    }
}