// https://school.programmers.co.kr/learn/courses/30/lessons/12904

class Solution
{
    public int solution(String s)
    {
        for (int length = s.length(); length >= 0; length--) {
            if (hasPalindrome(s, length)) {
                return length;
            }
        }

        return 0;
    }

    private boolean hasPalindrome(String s, int length) {
        for (int i = 0; i + length <= s.length(); i++) {
            boolean isPalindrome = true;

            for (int j = 0; j < (length / 2); j++) {
                if (s.charAt(i + j) != s.charAt(i + (length - 1 - j))) {
                    isPalindrome = false;
                    break;
                }
            }

            if (isPalindrome) {
                return true;
            }
        }

        return false;
    }
}