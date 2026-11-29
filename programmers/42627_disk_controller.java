// https://school.programmers.co.kr/learn/courses/30/lessons/42627

import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        Arrays.sort(jobs, Comparator.comparingInt((int[] job) -> job[0]));

        PriorityQueue<Job> scheduler = new PriorityQueue<>(
            Comparator.comparingInt(Job::time)
            .thenComparingInt(Job::start)
            .thenComparingInt(Job::no)
        );

        int turnaround = 0;
        for (int t = 0, i = 0, count = 0; count < jobs.length;) {
            while (i < jobs.length && t >= jobs[i][0]) {
                scheduler.offer(new Job(i, jobs[i][0], jobs[i][1]));
                ++i;
            }

            if (scheduler.isEmpty()) {
                t = jobs[i][0];
                continue;
            }

            Job job = scheduler.poll();
            t += job.time();
            turnaround += t - job.start();
            ++count;
        }

        return turnaround / jobs.length;
    }

    private record Job(int no, int start, int time) {}
}