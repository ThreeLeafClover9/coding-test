import java.util.*;

class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < rank.length; i++) {
            if (attendance[i]) {
                treeMap.put(rank[i], i);
            }
        }
        int answer = 0;
        int mul = 10000;
        for (Map.Entry<Integer, Integer> entry : treeMap.entrySet()) {
            if (mul <= 0) {
                break;
            }
            answer += mul * entry.getValue();
            mul /= 100;
        }
        return answer;
    }
}