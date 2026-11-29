class Solution {
    public String solution(String my_string, int k) {
        StringBuilder answer = new StringBuilder();
        answer.repeat(String.valueOf(my_string), k);
        return answer.toString();
    }
}