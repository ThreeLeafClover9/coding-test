import java.util.LinkedHashSet;

class Solution {
    public int[] solution(int[] arr, int k) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        int[] answer = new int[k];
        for (int i = 0; i < k; i++) {
            if (!set.isEmpty()) {
                answer[i] = set.getFirst();
                set.removeFirst();
            } else {
                answer[i] = -1;
            }
        }
        return answer;
    }
}