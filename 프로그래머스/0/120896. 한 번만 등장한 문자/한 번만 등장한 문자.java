import java.util.*;

class Solution {
    public String solution(String s) {
        String answer = "";
        TreeMap<Character, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            treeMap.put(c, treeMap.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : treeMap.entrySet()) {
            if (entry.getValue() == 1) {
                answer += entry.getKey();
            }
        }
        return answer;
    }
}