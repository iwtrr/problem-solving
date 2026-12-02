// https://school.programmers.co.kr/learn/courses/30/lessons/62048

class Solution {
    public long solution(int w, int h) {
        long answer = (long) w * h;

        for (long x = 0; x < w; x++) {
            answer -= (h * (x + 1) + w - 1) / w - h * x / w;
        }

        return answer;
    }
}