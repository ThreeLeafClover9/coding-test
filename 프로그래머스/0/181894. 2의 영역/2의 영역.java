import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int[] arr) {
        int start = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 2) {
                start = i;
                break;
            }
        }
        if (start == -1) {
            return new int[]{-1};
        }
        int end = -1;
        for (int i = arr.length -1; i >= 0; i--) {
            if (arr[i] == 2) {
                end = i;
                break;
            }
        }
        List<Integer> list = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            list.add(arr[i]);
        }
        return list.stream().mapToInt(i -> i).toArray();
    }
}