// https://school.programmers.co.kr/learn/courses/30/lessons/131701

import java.util.*;

class Solution {
    public int solution(int[] elements) {
        Set<Integer> answer = new HashSet<>();

        for (int len = 1; len <= elements.length; len++) {
            for (int i = 0; i < elements.length; i++) {
                int sum = 0;

                for (int j = i; j < i + len; j++) {
                    sum += elements[j % elements.length];
                }

                answer.add(sum);
            }
        }

        return answer.size();
    }
}