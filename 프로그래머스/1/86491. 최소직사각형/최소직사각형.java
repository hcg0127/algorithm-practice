import java.util.*;

class Solution {
    public int solution(int[][] sizes) {
        int mx1=0, mx2=0;
        
        for (int[] s : sizes) {
            mx1 = Math.max(mx1,Math.min(s[0],s[1]));
            mx2 = Math.max(mx2,Math.max(s[0],s[1]));
        }
        return mx1 * mx2;
    }
}