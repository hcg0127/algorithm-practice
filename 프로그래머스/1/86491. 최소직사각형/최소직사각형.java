import java.util.*;

class Solution {
    public int solution(int[][] sizes) {
        int mx1=0, mx2=0;
        
        for (int[] s : sizes) {
            Arrays.sort(s);
            mx1 = Math.max(s[0],mx1);
            mx2 = Math.max(s[1],mx2);
        }
        return mx1 * mx2;
    }
}