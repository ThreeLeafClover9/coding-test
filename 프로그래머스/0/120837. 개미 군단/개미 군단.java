class Solution {
    public int solution(int hp) {
        int answer = 0;
        int[] corps = new int[]{5, 3, 1};
        for (int i : corps) {
            answer += hp / i;
            hp %= i;
        }
        return answer;
    }
}