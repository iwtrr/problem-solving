// https://school.programmers.co.kr/learn/courses/30/lessons/132266

import java.util.*;

class Solution {
    public int[] solution(int n, int[][] roads, int[] sources, int destination) {
        int[] answer = new int[sources.length];
        Map<Integer, List<Integer>> connects = new HashMap<>();

        for (int[] road : roads) {
            connects.computeIfAbsent(road[0], k -> new ArrayList<>()).add(road[1]);
            connects.computeIfAbsent(road[1], k -> new ArrayList<>()).add(road[0]);
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);

        Deque<Integer> queue = new ArrayDeque<>();

        queue.offer(destination);
        dist[destination] = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int next : connects.getOrDefault(current, new ArrayList<>())) {
                if (dist[next] == -1) {
                    queue.offer(next);
                    dist[next] = dist[current] + 1;
                }
            }
        }

        for (int i = 0; i < sources.length; i++) {
            answer[i] = dist[sources[i]];
        }

        return answer;
    }
}