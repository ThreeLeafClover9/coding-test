import java.util.*;

class Solution {
    public int[] solution(int[] arr) {
        int i = 0;
        List<Integer> list = new ArrayList<>();
        while (i < arr.length) {
            if (list.isEmpty()) {
                list.add(arr[i]);
                i++;
            } else {
                if (list.getLast() == arr[i]) {
                    list.removeLast();
                    i++;
                } else {
                    list.add(arr[i]);
                    i++;
                }
            }
        }
        if (list.isEmpty()) {
            list.add(-1);
        }
        return list.stream().mapToInt(item -> item).toArray();
    }
}