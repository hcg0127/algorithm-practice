import java.util.*;

class Solution {

    List<Integer>[] list;
    int answer = 0;
    boolean[] visited;

    void bfs(int a) {
        answer++;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(a);
        visited[a] = true;

        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int next : list[cur]) {
                if (visited[next]) continue;
                q.offer(next);
                visited[next] = true;
            }
        }
    }

    public int solution(int n, int[][] computers) {
        visited = new boolean[n];
        list = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            list[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && computers[i][j] == 1) {
                    list[i].add(j);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i]) bfs(i);
        }

        return answer;
    }
}