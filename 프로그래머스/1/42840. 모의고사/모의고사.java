import java.util.*;

class Solution {
    public int[] solution(int[] answers) {
        int[] scores = {0,0,0}, a1 = {1,2,3,4,5}, a2 = {2,1,2,3,2,4,2,5}, a3 = {3,3,1,1,2,2,4,4,5,5};
        int n = answers.length;
        
        for (int i=0; i<n; i++) {
            int tmp = answers[i];
            if (tmp==a1[i%a1.length]) scores[0]++;
            if (tmp==a2[i%a2.length]) scores[1]++;
            if (tmp==a3[i%a3.length]) scores[2]++;
        }
        
        int mx = Math.max(scores[0], Math.max(scores[1],scores[2]));
        List<Integer> list = new ArrayList<>();
        for (int i=0; i<3; i++) {
            if (mx==scores[i]) list.add(i+1);
        }
        
        int[] answer = new int[list.size()];
        for (int i=0; i<list.size(); i++) {
            answer[i] = list.get(i);
        }
        return answer;
    }
}