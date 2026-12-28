import java.util.*;

class Solution {
        
    boolean canConvert(String a, String b) {
        int diff = 0;
        for (int i=0; i<a.length(); i++) {
            if (a.charAt(i)!=b.charAt(i)) diff++;
        }
        return diff == 1;
    }
    
    public int solution(String begin, String target, String[] words) {
        
        boolean flag = false;
        for (String w : words) {
            if (w.equals(target)) flag = true; 
        }
        if (!flag) return 0;
        
        int answer = 0, n = words.length;
        boolean[] visited = new boolean[n];
        Queue<int[]> q = new ArrayDeque<>();
        for (int i=0; i<n; i++) {
            String w = words[i];
            if (canConvert(begin,w)) {
                q.offer(new int[]{i,1});
                visited[i] = true;
            }
        }
        
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (target.equals(words[cur[0]])) return cur[1];
            
            for (int i=0; i<n; i++) {
                if (!visited[i] && canConvert(words[cur[0]],words[i])) {
                    q.offer(new int[]{i,cur[1]+1});
                    visited[i] = true;
                }
            }
        }
        
        return answer;
    }
}