import java.util.*;

class Solution {
    
    int answer = 0, n;
    int[] arr;
    
    void dfs(int cnt, int target, int cur) {
        if (cnt==n) {
            if (cur == target) answer++;
            return;
        }
        dfs(cnt+1,target,cur+arr[cnt]);
        dfs(cnt+1,target,cur-arr[cnt]);
    }
    
    public int solution(int[] numbers, int target) {
        arr = numbers;
        n = numbers.length;
        
        dfs(0,target,0);
        
        return answer;
    }
}