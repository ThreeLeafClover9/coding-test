import java.util.HashMap;
import java.util.Map;

class Solution {
    public int solution(int[] array) {
        int answer = 0;
        
        Map<Integer, Integer> hashMap = new HashMap<>();
        for (int num : array) {
            hashMap.put(num, hashMap.getOrDefault(num, 0) + 1);
        }
        int maxFreq = 0;
        for (Map.Entry<Integer, Integer> entry : hashMap.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                answer = entry.getKey();
            } else if (entry.getValue() == maxFreq) {
                answer = -1;
            }
        }
        
        return answer;
    }
}