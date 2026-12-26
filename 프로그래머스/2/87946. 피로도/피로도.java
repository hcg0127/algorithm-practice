import java.util.*;

class Solution {
    
    int n,answer=0;
    boolean[] visited;
    int[][] dun;
    
    void back(int hp, int cnt) {
        answer = Math.max(answer,cnt);
        if (answer==n) return;
        
        for (int i=0; i<n; i++) {
            if (!visited[i] && dun[i][0]<=hp) {
                visited[i] = true;
                back(hp-dun[i][1],cnt+1);
                visited[i] = false;
            }
        }
    }
    
    public int solution(int k, int[][] dungeons) {
        
        n = dungeons.length;
        visited = new boolean[n];
        dun = dungeons;
        
        back(k,0);
        
        return answer;
    }
}