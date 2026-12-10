// https://leetcode.com/problems/01-matrix

import java.util.*;

class Solution {
    private static final int[] DY = {-1, 1, 0, 0};
    private static final int[] DX = {0, 0, -1, 1};

    public int[][] updateMatrix(int[][] mat) {
        Deque<Node> queue = new ArrayDeque<>();

        int[][] dist = new int[mat.length][mat[0].length];

        for (int y = 0; y < mat.length; y++) {
            for (int x = 0; x < mat[0].length; x++) {
                if (mat[y][x] == 0) {
                    dist[y][x] = 0;
                    queue.add(new Node(y, x));
                } else {
                    dist[y][x] = -1;
                }
            }
        }

        while (!queue.isEmpty()) {
            Node node = queue.poll();

            for (int j = 0; j < 4; j++) {
                int ny = node.y() + DY[j];
                int nx = node.x() + DX[j];

                if (ny >= 0 && nx >= 0 && ny < dist.length && nx < dist[0].length
                        && dist[ny][nx] == -1) {
                    dist[ny][nx] = dist[node.y()][node.x()] + 1;
                    queue.add(new Node(ny, nx));
                }
            }
        }

        return dist;
    }

    private record Node(int y, int x) {}
}