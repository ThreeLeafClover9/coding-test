class Solution {
    public String solution(int[] numLog) {
        String answer = "";
        for (int i = 0; i < numLog.length - 1; i++) {
            answer += manipulate(numLog[i], numLog[i + 1]);
        }
        return answer;
    }
    
    public String manipulate(int start, int end) {
        int num = end - start;
        if (num == 1) {
            return "w";
        } else if (num == -1) {
            return "s";
        } else if (num == 10) {
            return "d";
        } else {
            return "a";
        } 
    }
}