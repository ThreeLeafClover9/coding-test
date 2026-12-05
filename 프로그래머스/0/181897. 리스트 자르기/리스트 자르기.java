import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[] solution(int n, int[] slicer, int[] num_list) {
        List<Integer> list = new ArrayList<>();
        for (int num : num_list) {
            list.add(num);
        }
        if (n == 1) {
            list =  list.subList(0, slicer[1] + 1);
        } else if (n == 2) {
            list =  list.subList(slicer[0], num_list.length);
        } else if (n == 3) {
            list = list.subList(slicer[0], slicer[1] + 1);
        } else {
            list = new ArrayList<>();
            for (int i = slicer[0]; i <= slicer[1]; i += 2) {
                list.add(num_list[i]);
            }
        }
        return list.stream().mapToInt(i -> i).toArray();
    }
}