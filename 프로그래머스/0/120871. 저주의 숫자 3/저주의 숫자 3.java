class Solution {
    public int solution(int n) {
        int answer = 0;
        for (int i = 0; i < n; i++) {
            answer = x3(answer);
        }
        return answer;
    }
    
    public int x3(int n) {
        n++;
        boolean x3 = true;
        while (x3) {
            if (n % 3 == 0) {
                n++;
            } else if (String.valueOf(n).contains("3")) {
                n++;
            } else {
                x3 = false;
            }
        }
        return n;
    }
}