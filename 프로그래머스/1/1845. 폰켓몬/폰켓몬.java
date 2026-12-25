import java.util.*;

class Solution {
    public int solution(int[] nums) {
        
        HashSet<Integer> hs = new HashSet<>();
        for (int n : nums) {
            hs.add(n);
        }
        int hsn = hs.size(), n = nums.length;
        
        return Math.min(hsn,n/2);
    }
}