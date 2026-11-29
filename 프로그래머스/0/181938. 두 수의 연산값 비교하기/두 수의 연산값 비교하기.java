class Solution {
    public int solution(int a, int b) {
        int answer = 0;
        
        String A = String.valueOf(a);
        String B = String.valueOf(b);
        answer = Math.max(Integer.parseInt(A + B), 2 * a * b);
        
        return answer;
    }
}