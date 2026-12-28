import java.util.*;

class Solution {

    int n;
    boolean[] visited;
    String[][] t;
    String[] path;
    String[] answer;
    boolean found = false;

    void dfs(String cur, int cnt) {
        if (found) return;

        if (cnt == n) {
            answer = path.clone();
            found = true;
            return;
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i] && t[i][0].equals(cur)) {
                visited[i] = true;
                path[cnt + 1] = t[i][1];
                dfs(t[i][1], cnt + 1);
                visited[i] = false;
            }
        }
    }

    public String[] solution(String[][] tickets) {
        n = tickets.length;
        t = tickets;

        Arrays.sort(t, (a, b) -> {
            if (!a[1].equals(b[1])) return a[1].compareTo(b[1]);
            return a[0].compareTo(b[0]);
        });

        visited = new boolean[n];
        path = new String[n + 1];
        path[0] = "ICN";

        dfs("ICN", 0);

        return answer;
    }
}