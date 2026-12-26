import java.util.*;

class Solution {

    List<Integer>[] edge;
    boolean[] visited;

    int cut(int v1, int v2) {
        Queue<Integer> q = new ArrayDeque<>();
        Arrays.fill(visited, false);
        int s = 1;
        q.offer(v1);
        visited[v1] = true;

        while (!q.isEmpty()) {
            int cv = q.poll();
            for (int next : edge[cv]) {
                if (next == v2 || visited[next]) continue;
                q.offer(next);
                visited[next] = true;
                s++;
            }
        }
        return s;
    }

    public int solution(int n, int[][] wires) {
        edge = new ArrayList[n + 1];
        visited = new boolean[n + 1];
        for (int i = 1; i <= n; i++) {
            edge[i] = new ArrayList<>();
        }

        for (int[] w : wires) {
            edge[w[0]].add(w[1]);
            edge[w[1]].add(w[0]);
        }

        int ans = Integer.MAX_VALUE;
        for (int[] w : wires) {
            ans = Math.min(ans, Math.abs(n - 2 * cut(w[1], w[0])));
        }
        return ans;
    }
}
