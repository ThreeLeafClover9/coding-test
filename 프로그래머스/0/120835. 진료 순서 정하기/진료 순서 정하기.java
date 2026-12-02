import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

class Solution {
    public int[] solution(int[] emergency) {
        TreeMap<Integer, Integer> treeMap = new TreeMap<>(Collections.reverseOrder());
        for (int i = 0; i < emergency.length; i++) {
            treeMap.put(emergency[i], i);
        }
        int[] answer = new int[emergency.length];
        int index = 1;
        for (Map.Entry<Integer, Integer> entry : treeMap.entrySet()) {
            answer[entry.getValue()] = index;
            index++;
        }
        return answer;
    }
}