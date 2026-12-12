class Solution {
    public String[] solution(String my_str, int n) {
        int length = Math.ceilDiv(my_str.length(), n);
        String[] answer = new String[length];
        for (int i = 0; i < length; i++) {
            answer[i] = my_str.substring(i * n, Math.min(my_str.length(), (i + 1) * n));
        }
        return answer;
    }
}