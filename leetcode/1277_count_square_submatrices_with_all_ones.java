// https://leetcode.com/problems/count-square-submatrices-with-all-ones

class Solution {
    public int countSquares(int[][] matrix) {
        int squares = 0;

        for (int y = 0; y < matrix.length; y++) {
            for (int x = 0; x < matrix[0].length; x++) {
                if (matrix[y][x] == 1) {
                    int up = y > 0 ? matrix[y - 1][x] : 0;
                    int left = x > 0 ? matrix[y][x - 1] : 0;
                    int diag = (y > 0 && x > 0) ? matrix[y - 1][x - 1] : 0;

                    matrix[y][x] = Math.min(diag, Math.min(up, left)) + 1;
                    squares += matrix[y][x];
                }
            }
        }

        return squares;
    }
}