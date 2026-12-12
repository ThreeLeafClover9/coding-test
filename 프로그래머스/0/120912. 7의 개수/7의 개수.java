class Solution {
    public int solution(int[] array) {
        int answer = 0;
        for (int num : array) {
            while (num > 0) {
                int index = num % 10;
                if (index != 0 && index % 7 == 0) {
                    answer++;
                }
                num /= 10;
            }
        }
        return answer;
    }
}