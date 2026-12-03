class Solution {
    public int solution(int balls, int share) {
        double answer = 1;
        if (share > balls / 2) {
            share = balls - share;
        }
        for (int i = 0; i < share; i++) {
            answer *= (balls - i);
            answer /= (share - i);
        }

        return (int) Math.round(answer);
    }
}