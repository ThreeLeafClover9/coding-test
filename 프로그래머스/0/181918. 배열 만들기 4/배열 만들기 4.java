import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int[] arr) {
        List<Integer> list = new ArrayList<>();
        int i = 0;
        while (i < arr.length) {
            int num = arr[i];
            if (list.isEmpty()) {
                list.add(num);
                i++;
            } else if (list.getLast() < num) {
                list.add(num);
                i++;
            } else {
                list.removeLast();
            }
        }
        return list.stream().mapToInt(item -> item).toArray();
    }
}