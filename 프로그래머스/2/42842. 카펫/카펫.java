import java.util.*;

class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = {0,0};
        
        List<Integer> list = new ArrayList<>();
        for (int i=1; i*i<=yellow; i++) {
            if (yellow%i!=0) continue;
            int w = yellow/i;
            if (brown == (i+w)*2+4) return new int[]{w+2,i+2};
        }
        
        return answer;
    }
}