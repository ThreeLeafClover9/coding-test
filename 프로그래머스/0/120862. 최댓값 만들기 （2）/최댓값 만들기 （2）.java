import java.util.Arrays;

class Solution {
    public int solution(int[] numbers) {
        Arrays.sort(numbers);
        int index = numbers.length - 1;
        return Math.max(numbers[0] * numbers[1], (numbers[index] * numbers[index - 1]));
    }
}