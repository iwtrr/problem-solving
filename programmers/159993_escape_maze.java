// https://school.programmers.co.kr/learn/courses/30/lessons/159993

import java.util.*;

class Solution {
    private final int[] DY = {-1,1,0,0};
    private final int[] DX = {0,0,-1,1};

    public int solution(String[] maps) {
        Point S = null, E = null, L = null;

        for (int y = 0; y < maps.length; y++) {
            for (int x = 0; x < maps[0].length(); x++) {
                if (maps[y].charAt(x) == 'S') {
                    S = new Point(y, x);
                } else if (maps[y].charAt(x) == 'E') {
                    E = new Point(y, x);
                } else if (maps[y].charAt(x) == 'L') {
                    L = new Point(y, x);
                }
            }
        }

        int minDistL = minDist(maps, S, L);
        if (minDistL == -1) {
            return -1;
        }

        int minDistE = minDist(maps, L, E);

        return minDistE == -1 ? -1 : minDistL + minDistE;
    }

    private int minDist(String[] maps, Point from, Point to) {
        Deque<Node> queue = new ArrayDeque<>();
        Set<Point> visited = new HashSet<>();

        queue.offer(new Node(from, 0));
        visited.add(from);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            if (current.p().equals(to)) {
                return current.dist();
            }

            for (int i = 0; i < 4; i++) {
                Point np = new Point(current.p().y() + DY[i], current.p().x() + DX[i]);
                if (np.y() < 0 || np.x() < 0 || np.y() >= maps.length || np.x() >= maps[0].length()
                        || maps[np.y()].charAt(np.x()) == 'X') {
                    continue;
                }

                if (!visited.contains(np)) {
                    queue.add(new Node(np, current.dist() + 1));
                    visited.add(np);
                }
            }
        }

        return -1;
    }

    private record Point(int y, int x) {}
    private record Node(Point p, int dist) {}
}