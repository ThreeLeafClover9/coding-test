import java.util.Arrays;

class Solution {
    public int[] solution(int[] arr) {
        int length = arr.length;
        int index = 1;
        while (index< length) {
            index *= 2;
        }
        int[] answer = new int[index];
        Arrays.fill(answer, 0);
        for (int i = 0; i < length; i++) {
            answer[i] = arr[i];
        }
        return answer;
    }
}