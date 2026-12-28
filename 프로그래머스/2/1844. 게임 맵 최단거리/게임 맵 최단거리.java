import java.util.*;

class Solution {
    
    int n,m;
    int[] dx = new int[]{0,1,0,-1}, dy = new int[]{1,0,-1,0};
    int[][] board,visited;
    
    void bfs(int a, int b) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{a,b});
        visited[a][b] = 1;
        
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (cur[0]==n-1 && cur[1]==m-1) return;
            
            for (int i=0; i<4; i++) {
                int nx = cur[0] + dx[i], ny = cur[1] + dy[i];
                if (nx<0 || ny<0 || nx>=n || ny>=m || visited[nx][ny]>0 || board[nx][ny]==0) continue;
                q.offer(new int[]{nx,ny});
                visited[nx][ny] = visited[cur[0]][cur[1]] + 1;
            }
        }
    }
    
    public int solution(int[][] maps) {
        n = maps.length;
        m = maps[0].length;
        board = maps;
        visited = new int[n][m];
        
        bfs(0,0);
        
        if (visited[n-1][m-1]>0) return visited[n-1][m-1];
        return -1;
    }
}