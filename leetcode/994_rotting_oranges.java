// https://leetcode.com/problems/rotting-oranges

import java.util.*;

class Solution {
    private static final int[] DY = {-1,1,0,0};
    private static final int[] DX = {0,0,-1,1};

    public int orangesRotting(int[][] grid) {
        Deque<Position> queue = new ArrayDeque<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new Position(i, j));
                }
            }
        }

        int min = queue.isEmpty() ? 0 : -1;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                Position current = queue.poll();

                for (int j = 0; j < 4; j++) {
                    int ny = current.y() + DY[j];
                    int nx = current.x() + DX[j];

                    if (ny >= 0 && ny < grid.length
                        && nx >= 0 && nx < grid[0].length
                        && grid[ny][nx] == 1) {
                        queue.offer(new Position(ny, nx));
                        grid[ny][nx] = 2;
                    }
                }
            }

            ++min;
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }

        return min;
    }

    private record Position(int y, int x) {}
}