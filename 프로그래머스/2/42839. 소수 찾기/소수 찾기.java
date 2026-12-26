import java.util.*;

class Solution {

    int n;
    HashSet<Integer> hs = new HashSet<>();
    boolean[] visited;

    boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) return false;
        }
        return true;
    }

    void back(int cnt, String str, String nums) {
        if (!str.isEmpty()) {
            int num = Integer.parseInt(str);
            if (isPrime(num)) hs.add(num);
        }
        if (cnt == n) return;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;
                back(cnt + 1, str + nums.charAt(i), nums);
                visited[i] = false;
            }
        }
    }

    public int solution(String numbers) {
        n = numbers.length();
        visited = new boolean[n];

        back(0, "", numbers);

        return hs.size();
    }
}
