import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        int[] answer = {0,0};
        
        TreeMap<Integer, Integer> m = new TreeMap<>();
        
        for (String op : operations) {
            String cmd = op.substring(0, 1);
            int num = Integer.parseInt(op.substring(2));
            
            if (cmd.equals("I")) m.put(num, m.getOrDefault(num,0)+1);
            else if (cmd.equals("D") && !m.isEmpty()) {
                int key = (num==-1) ? m.firstKey() : m.lastKey(), value = m.get(key);
                if (value==1) m.remove(key);
                else m.put(key,value-1);
            }
        }
        
        if (!m.isEmpty()) {
            answer = new int[]{m.lastKey(), m.firstKey()};
        }
        return answer;
    }
}