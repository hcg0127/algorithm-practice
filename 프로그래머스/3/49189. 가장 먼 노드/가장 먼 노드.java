import java.util.*;

class Solution {
    public int solution(int n, int[][] edge) {
        int answer = 0;
        
        List<Integer>[] list = new ArrayList[n+1];
        for (int i=0; i<=n; i++) {
            list[i] = new ArrayList<>();
        }
        for (int[] e : edge) {
            list[e[0]].add(e[1]);
            list[e[1]].add(e[0]);
        }
        
        boolean[] visited = new boolean[n+1];
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{1,0});
        visited[1] = true;
        int[] arr = new int[n+1];
        int mx = 0;
        
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            arr[cur[0]] = cur[1];
            mx = Math.max(mx,cur[1]);
            
            for (int next : list[cur[0]]) {
                if (!visited[next]) {
                    q.offer(new int[]{next,cur[1]+1});
                    visited[next] = true;
                }
            }
        }
        
        for (int i : arr) {
            if (i == mx) answer++;
        }
        
        return answer;
    }
}