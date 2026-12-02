class Solution {
    public String solution(String my_string, int[][] queries) {
        String answer = "";
        for (int[] query : queries) {
            answer = "";
            answer += my_string.substring(0, query[0]);
            answer += new StringBuilder(my_string.substring(query[0], query[1] + 1)).reverse().toString();
            answer += my_string.substring(query[1] + 1);
            my_string = answer;
        }
        return answer;
    }
}