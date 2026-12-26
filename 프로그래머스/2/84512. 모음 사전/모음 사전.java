class Solution {
    static final char[] VOWELS = {'A', 'E', 'I', 'O', 'U'};
    int count = 0;
    int answer = 0;

    void dfs(String cur, String target) {
        if (answer != 0 || cur.length() == 5) return;

        for (char c : VOWELS) {
            String next = cur + c;
            count++;
            if (next.equals(target)) {
                answer = count;
                return;
            }
            dfs(next, target);
        }
    }

    public int solution(String word) {
        dfs("", word);
        return answer;
    }
}
