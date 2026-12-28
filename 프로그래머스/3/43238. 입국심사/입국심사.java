import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long maxTime = 0;
        for (int t : times) {
            if (t > maxTime) {
                maxTime = t;
            }
        }

        long left = 1L;
        long right = maxTime * n;
        long answer = right;

        while (left <= right) {
            long mid = left + (right - left) / 2;

            long total = 0;
            for (int t : times) {
                total += mid / t;
                if (total >= n) {
                    break;
                }
            }

            if (total >= n) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return answer;
    }
}