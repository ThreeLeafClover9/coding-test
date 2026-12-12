import java.util.Arrays;

class Solution {
    public int solution(int[] array, int height) {
        int length = array.length;
        int answer = length;
        Arrays.sort(array);
        for (int i = 0; i < length; i++) {
            if (array[length - i - 1] <= height) {
                answer = i;
                break;
            }
        }
        return answer;
    }
}