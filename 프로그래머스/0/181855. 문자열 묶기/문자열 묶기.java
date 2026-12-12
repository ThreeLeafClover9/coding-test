import java.util.TreeMap;

class Solution {
    public int solution(String[] strArr) {
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for (String str : strArr) {
            int length = str.length();
            treeMap.put(length, treeMap.getOrDefault(length, 0) + 1);
        }
        int answer = 0;
        for (Integer value : treeMap.values()) {
            if (value > answer) {
                answer = value;
            }
        }
        return answer;
    }
}