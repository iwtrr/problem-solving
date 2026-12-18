// https://school.programmers.co.kr/learn/courses/30/lessons/154540

import java.util.*;

class Solution {
    private static final int[] DY = { -1, 1, 0, 0 };
    private static final int[] DX = { 0, 0, -1, 1 };

    public int[] solution(String[] maps) {
        Set<Position> visited = new HashSet<>();
        List<Integer> dayList = new ArrayList<>();

        for (int y = 0; y < maps.length; y++) {
            for (int x = 0; x < maps[0].length(); x++) {
                Position pos = new Position(y, x);

                if (maps[y].charAt(x) != 'X' && !visited.contains(pos)) {
                    dayList.add(days(maps, visited, pos));
                }
            }
        }

        if (dayList.isEmpty()) {
            return new int[] { -1 };
        }

        return dayList.stream()
            .mapToInt(i -> i)
            .sorted()
            .toArray();
    }

    private int days(String[] maps, Set<Position> visited, Position pos) {
        Deque<Position> queue = new ArrayDeque<>();

        queue.offer(pos);
        visited.add(pos);

        int days = maps[pos.y()].charAt(pos.x()) - '0';

        while (!queue.isEmpty()) {
            Position current = queue.poll();

            for (int i = 0; i < 4; i++) {
                int ny = current.y() + DY[i];
                int nx = current.x() + DX[i];

                if (ny < 0 || ny >= maps.length || nx < 0 || nx >= maps[0].length()) {
                    continue;
                }

                Position next = new Position(ny, nx);

                if (maps[ny].charAt(nx) != 'X' && !visited.contains(next)) {
                    queue.offer(next);
                    visited.add(next);

                    days += maps[ny].charAt(nx) - '0';
                }
            }
        }

        return days;
    }

    private record Position(int y, int x) {}
}