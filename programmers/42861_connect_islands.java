// https://school.programmers.co.kr/learn/courses/30/lessons/42861

import java.util.*;

class Solution {
    private int[] parent;

    public int solution(int n, int[][] costs) {
        int answer = 0;
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        Arrays.sort(costs, Comparator.comparingInt(cost -> cost[2]));

        for (int[] cost : costs) {
            if (union(cost[0], cost[1])) {
                answer += cost[2];
            }
        }

        return answer;
    }

    private int find(int i) {
        if (parent[i] == i) {
            return i;
        }

        return parent[i] = find(parent[i]);
    }

    private boolean union(int i, int j) {
        int ri = find(i);
        int rj = find(j);

        if (ri == rj) {
            return false;
        }

        parent[rj] = ri;

        return true;
    }
}