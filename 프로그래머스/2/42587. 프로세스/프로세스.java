import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        Queue<int[]> q = new ArrayDeque<>();

        for (int i = 0; i < priorities.length; i++) {
            q.offer(new int[]{priorities[i], i});
            pq.offer(priorities[i]);
        }

        int cnt = 0;
        while (!q.isEmpty()) {
            int[] tmp = q.poll();
            if (tmp[0] == pq.peek()) {
                pq.poll();
                cnt++;
                if (tmp[1] == location) {
                    return cnt;
                }
            } else {
                q.offer(tmp);
            }
        }

        return cnt;
    }
}
