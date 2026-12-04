// https://school.programmers.co.kr/learn/courses/30/lessons/135807

class Solution {
    public int solution(int[] arrayA, int[] arrayB) {
        int gcdA = gcd(arrayA);
        int gcdB = gcd(arrayB);

        int maxA = nonDivisible(gcdA, arrayB) ? gcdA : 0;
        int maxB = nonDivisible(gcdB, arrayA) ? gcdB : 0;

        return Math.max(maxA, maxB);
    }

    private boolean nonDivisible(int div, int[] arr) {
        for (int n : arr) {
            if (n % div == 0) {
                return false;
            }
        }

        return true;
    }

    private int gcd(int[] arr) {
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {
            result = gcd(result, arr[i]);
        }

        return result;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}