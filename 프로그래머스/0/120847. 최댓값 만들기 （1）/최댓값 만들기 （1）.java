import java.util.ArrayList;
import java.util.List;

class Solution {
    public int solution(int[] numbers) {
        List<Integer> list = new ArrayList<>();
        for (int number : numbers) {
            list.add(number);
        }
        int[] array = list.stream().sorted().mapToInt(i -> i).toArray();
        return array[numbers.length - 1] * array[numbers.length - 2];
    }
}