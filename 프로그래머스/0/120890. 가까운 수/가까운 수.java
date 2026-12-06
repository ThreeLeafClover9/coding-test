class Solution {
    public int solution(int[] array, int n) {
        int answer = 200;
        int distance = 100;
        for (int num : array) {
            int abs = Math.abs(n - num);
            if (abs < distance) {
                answer = num;
                distance = abs;
            } else if (abs == distance) {
                answer = Math.min(answer, num);
            }
        }
        return answer;
    }
}