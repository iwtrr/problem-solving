// https://school.programmers.co.kr/learn/courses/30/lessons/43162

class Solution {
    private int[] parent;

    public int solution(int n, int[][] computers) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int answer = n;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < computers[i].length; j++) {
                if (computers[i][j] == 0) {
                    continue;
                }

                if (union(i, j)) {
                    --answer;
                }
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