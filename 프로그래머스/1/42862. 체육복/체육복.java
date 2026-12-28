import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int[] clothes = new int[n + 2];
        Arrays.fill(clothes, 1);

        for (int i : lost) {
            clothes[i]--;
        }
        for (int i : reserve) {
            clothes[i]++;
        }

        for (int i = 1; i <= n; i++) {
            if (clothes[i] == 2) {
                if (clothes[i - 1] == 0) {
                    clothes[i - 1]++;
                    clothes[i]--;
                } else if (clothes[i + 1] == 0) {
                    clothes[i + 1]++;
                    clothes[i]--;
                }
            }
        }

        int answer = 0;
        for (int i = 1; i <= n; i++) {
            if (clothes[i] >= 1) {
                answer++;
            }
        }
        return answer;
    }
}