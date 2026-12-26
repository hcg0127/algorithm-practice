import java.util.*;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        
        int n = commands.length;
        int[] answer = new int[n];
        for (int i=0; i<n; i++) {
            int[] com = commands[i];
            int[] sub = Arrays.copyOfRange(array, com[0]-1, com[1]);
            Arrays.sort(sub);
            answer[i] = sub[com[2]-1];
        }
        
        return answer;
    }
}