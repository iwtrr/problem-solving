// https://school.programmers.co.kr/learn/courses/30/lessons/42626

import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (int s : scoville) {
            pq.offer((long) s);
        }

        int count = 0;

        while (!pq.isEmpty()) {
            long lowest = pq.poll();

            if (lowest >= K) {
                return count;
            }

            if (pq.isEmpty()) {
                break;
            }

            long nextLowest = pq.poll();

            pq.offer(lowest + (nextLowest * 2));

            ++count;
        }

        return -1;
    }
}