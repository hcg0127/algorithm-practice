import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        
        HashMap<String,Integer> hm = new HashMap<>();
        for (String c : completion) {
            hm.put(c,hm.getOrDefault(c,0)+1);
        }
        for (String p : participant) {
            int num = hm.getOrDefault(p,0);
            if (num==0) return p;
            else hm.put(p,num-1);
        }
        
        return answer;
    }
}