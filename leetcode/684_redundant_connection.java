// https://leetcode.com/problems/redundant-connection

class Solution {
    private int[] parent;

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        parent = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            if (!union(edge[0], edge[1])) {
                return edge;
            }
        }

        return new int[] {};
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