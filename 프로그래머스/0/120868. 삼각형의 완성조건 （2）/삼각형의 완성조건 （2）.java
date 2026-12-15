import java.util.Arrays;

class Solution {
    public int solution(int[] sides) {
        Arrays.sort(sides);
        int sideA = sides[0];
        int sideB = sides[1];
        int answer = 0;
        for (int i = 1; i < sideA + sideB; i++) {
            if (i < sideB) {
                if (i + sideA > sideB) {
                    answer++;
                }
            } else {
                answer++;
            } 
        }
        return answer;
    }
}