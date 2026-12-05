import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(String my_string) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            if (c >= '0' && c <= '9') {
                list.add((int) c - 48);
            }
        }
        return list.stream().sorted().mapToInt(i -> i).toArray();
    }
}