// https://school.programmers.co.kr/learn/courses/30/lessons/76502

import java.util.*;

class Solution {
    public int solution(String s) {
        Map<Character, Character> pairs = Map.of('[', ']', '(', ')', '{', '}');

        int answer = 0;
        for (int i = 0; i < s.length(); i++) {
            String str = s.substring(i, s.length()) + s.substring(0, i);

            Deque<Character> stack = new ArrayDeque<>();
            boolean isCorrect = true;

            for (char c : str.toCharArray()) {
                if (pairs.containsKey(c)) {
                    stack.push(c);
                } else if (stack.isEmpty() || pairs.get(stack.pop()) != c) {
                    isCorrect = false;
                    break;
                }
            }
            if (isCorrect && stack.isEmpty()) {
                ++answer;
            }
        }

        return answer;
    }
}