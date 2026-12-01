class Solution {
    public int solution(int n, String control) {
        int answer = n;
        for (int i = 0; i < control.length(); i++) {
            answer += manipulate(control.charAt(i));
        }
        return answer;
    }
    
    public int manipulate(char c) {
        if (c == 'w') {
            return 1;
        } else if (c == 's') {
            return -1;
        } else if (c == 'd') {
            return 10;
        } else {
            return -10;
        } 
    }
}