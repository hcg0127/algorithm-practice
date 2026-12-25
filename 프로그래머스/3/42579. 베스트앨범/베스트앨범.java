import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        Map<String, Integer> total = new HashMap<>();
        Map<String, List<int[]>> songs = new HashMap<>();

        for (int i = 0; i < genres.length; i++) {
            String g = genres[i];
            int p = plays[i];

            total.put(g, total.getOrDefault(g, 0) + p);

            if (!songs.containsKey(g)) {
                songs.put(g, new ArrayList<>());
            }
            songs.get(g).add(new int[]{p, i});
        }

        List<String> genreOrder = new ArrayList<>(total.keySet());
        genreOrder.sort((a, b) -> Integer.compare(total.get(b), total.get(a)));

        List<Integer> picked = new ArrayList<>();
        for (String g : genreOrder) {
            List<int[]> list = songs.get(g);
            list.sort((a, b) -> {
                if (a[0] != b[0]) return Integer.compare(b[0], a[0]);
                return Integer.compare(a[1], b[1]);
            });

            int limit = Math.min(2, list.size());
            for (int i = 0; i < limit; i++) {
                picked.add(list.get(i)[1]);
            }
        }

        int[] answer = new int[picked.size()];
        for (int i = 0; i < picked.size(); i++) {
            answer[i] = picked.get(i);
        }
        return answer;
    }
}
