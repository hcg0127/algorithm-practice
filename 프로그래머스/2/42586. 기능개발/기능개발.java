import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        List<Integer> tmp = new ArrayList<>();
        int maxDay = 0;
        int cnt = 0;

        for (int i = 0; i < progresses.length; i++) {
            int remain = 100 - progresses[i];
            int day = (remain + speeds[i] - 1) / speeds[i];

            if (i == 0) {
                maxDay = day;
                cnt = 1;
            } else if (day <= maxDay) {
                cnt++;
            } else {
                tmp.add(cnt);
                maxDay = day;
                cnt = 1;
            }
        }

        if (cnt > 0) {
            tmp.add(cnt);
        }

        int[] answer = new int[tmp.size()];
        for (int i = 0; i < tmp.size(); i++) {
            answer[i] = tmp.get(i);
        }
        return answer;
    }
}
