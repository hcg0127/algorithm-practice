import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        List<Integer> list = new ArrayList<>();
        for (int i=0; i<speeds.length; i++) {
            list.add((int)Math.ceil((double)(100-progresses[i])/speeds[i]));
        }
        
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> tmp = new ArrayList<>();
        int cnt = 1;
        for (int i=0; i<list.size(); i++) {
            int num = list.get(i);
            if (stack.isEmpty()) {
                stack.push(num);
            }
            else if (stack.peek() >= num) {
                cnt++;
            } else {
                stack.pop();
                tmp.add(cnt);
                stack.push(list.get(i));
                cnt = 1;
            }
        }
        
        if (!stack.isEmpty()) tmp.add(cnt);
        
        int[] answer = new int[tmp.size()];
        for (int i=0; i<tmp.size(); i++) {
            answer[i] = tmp.get(i);
        }
        return answer;
    }
}