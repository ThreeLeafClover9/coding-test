import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int l, int r) {
        int[] answer = {};
        List<Integer> integers = new ArrayList<>();
        outer:
        for (int i = l; i <= r ; i++) {
            String str = String.valueOf(i);
            int length = str.length();
            for (int j = 0; j < length; j++) {
                char c = str.charAt(j);
                if (!(c == '0' || c == '5')) {
                    continue outer;
                }
            }
            integers.add(i);
        }
        if (integers.isEmpty()) {
            integers.add(-1);
        }
        return integers.stream().mapToInt(i -> i).toArray();
    }
}