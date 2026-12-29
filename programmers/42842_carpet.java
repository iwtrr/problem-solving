// https://school.programmers.co.kr/learn/courses/30/lessons/42842

class Solution {
    public int[] solution(int brown, int yellow) {
        int yh = 1;
        int yw = 1;

        for (; yh <= Math.sqrt(brown + yellow); ++yh) {
            yw = (yellow + yh - 1) / yh;

            if (2 * (yw + yh) + 4 == brown) {
                break;
            }
        }

        return new int[] { yw + 2, yh + 2 };
    }
}