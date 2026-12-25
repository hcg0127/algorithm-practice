import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        Queue<int[]> bridge = new ArrayDeque<>();
        int curWeight = 0;
        int time = 0;
        int idx = 0;

        while (idx < truck_weights.length) {
            time++;

            if (!bridge.isEmpty() && bridge.peek()[1] == time) {
                curWeight -= bridge.poll()[0];
            }

            while (curWeight + truck_weights[idx] > weight) {
                int[] out = bridge.poll();
                time = out[1];
                curWeight -= out[0];
            }

            curWeight += truck_weights[idx];
            bridge.offer(new int[]{truck_weights[idx], time + bridge_length});
            idx++;
        }

        return time + bridge_length;
    }
}
