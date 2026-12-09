class Solution {
    public int solution(String myString, String pat) {
        int answer = 0;
        boolean con = true;
        int index = 0;
        while (con) {
            int indexOf = myString.indexOf(pat, index);
            if (indexOf >= 0) {
                index = indexOf + 1;
                answer++;
            } else {
                con = false;
            } 
        }
        return answer;
    }
}