import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        String answer = "";
        int n = numbers.length;
        String[] ss = new String[n];
        for (int i=0; i<n; i++) {
            ss[i] = String.valueOf(numbers[i]);
        }
        Arrays.sort(ss,(a,b) -> {
            return (b+a).compareTo(a+b);
        });
        
        if (ss[0].equals("0")) {
            return "0";
        }
        
        StringBuilder sb = new StringBuilder();
        for (String s : ss) {
            sb.append(s);
        }
        answer = sb.toString();
        return answer;
    }
}