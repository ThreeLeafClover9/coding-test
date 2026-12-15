import java.util.*;

class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        List<Integer> list = new ArrayList<>();
        for (int num : arr) {
            list.add(num);
        }
        for (int num : delete_list) {
            if (list.contains(num)) {
                list.remove(list.indexOf(num));
            }
        }
        return list.stream().mapToInt(i -> i).toArray();
    }
}