import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        
        PriorityQueue<Long> pq = new PriorityQueue<>();
        
        for (long s : scoville) {
            pq.offer(s);
        }
        
        while(true) {
            if (pq.size()<2 || pq.peek()>=K) break;
            long a = pq.poll(), b = pq.poll();
            pq.offer(a+b*2);
            answer++;
        }
        
        if (pq.peek()<K) answer = -1;
        return answer;
    }
}