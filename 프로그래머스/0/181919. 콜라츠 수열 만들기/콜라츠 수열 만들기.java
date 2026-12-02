import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int n) {
        List<Integer> list = new ArrayList<>();
        list.add(n);
        while (n != 1) {
            int num = collatz(n);
            list.add(num);
            n = num;
        }
        return list.stream().mapToInt(i -> i).toArray();
    }
    
    public int collatz(int x) {
        if (x % 2 == 0) {
            return x / 2;
        } else {
            return 3 * x + 1;
        }
    }
}