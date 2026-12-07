// https://school.programmers.co.kr/learn/courses/30/lessons/12936

import java.util.*;

class Solution {
    public int[] solution(int n, long k) {
        int[] answer = new int[n];
        List<Integer> items = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            items.add(i);
        }

        --k;

        long d = f(n);

        for (int i = 0; i < n; ++i) {
            d /= n - i;
            int idx = (int) (k / d);
            answer[i] = items.remove(idx);
            k %= d;
        }

        return answer;
    }

    private long f(long n) {
        return n <= 1 ? 1 : f(n - 1) * n;
    }
}