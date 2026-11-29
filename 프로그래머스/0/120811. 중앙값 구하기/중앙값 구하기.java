import java.util.Arrays;

class Solution {
    public int solution(int[] array) {
        int answer = 0;
        
        int[] sortedArray = Arrays.stream(array).sorted().toArray();
        answer = sortedArray[(array.length / 2)];
        
        return answer;
    }
}