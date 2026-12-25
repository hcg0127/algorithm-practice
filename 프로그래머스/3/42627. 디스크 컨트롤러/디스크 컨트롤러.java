import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        int answer = 0, n = jobs.length;
        
        int[][] task = new int[n][3];
        for (int i=0; i<n; i++) {
            task[i][0] = jobs[i][0];
            task[i][1] = jobs[i][1];;
            task[i][2] = i;
        }
        Arrays.sort(task, (a,b) -> {
            if (a[0]!=b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[2],b[2]);
        });
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> {
            if (a[1]!=b[1]) return Integer.compare(a[1],b[1]);
            if (a[0]!=b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[2],b[2]);
        });
        
        int t=0, idx=0, d=0, rt=0;
        while (d<n) {
            while (idx<n && task[idx][0]<=t) {
                pq.offer(task[idx++]);
            }
            
            if (pq.isEmpty()) {
                t = task[idx][0];
            } else {
                int[] cur = pq.poll();
                t += cur[1];
                rt += t - cur[0];
                d++;
            }
        }
        
        return rt/n;
    }
}