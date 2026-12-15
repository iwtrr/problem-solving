// https://school.programmers.co.kr/learn/courses/30/lessons/84512

import java.util.*;

class Solution {
    private Map<String, Integer> table = new HashMap<>();
    private char[] vowels = new char[] { 'A', 'E', 'I', 'O', 'U' };
    private int order = 0;

    public int solution(String word) {
        for (char vowel : vowels) {
            make(String.valueOf(vowel));
        }

        return table.get(word);
    }

    private void make(String word) {
        if (word.length() > 5) {
            return;
        }

        table.put(word, ++order);

        for (char vowel : vowels) {
            make(word + vowel);
        }
    }
}