import java.util.Map;
import java.util.TreeMap;
import java.util.stream.IntStream;

class Solution {
    public int solution(int a, int b, int c, int d) {
        int answer = 1;

        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        treeMap.put(a, treeMap.getOrDefault(a, 0) + 1);
        treeMap.put(b, treeMap.getOrDefault(b, 0) + 1);
        treeMap.put(c, treeMap.getOrDefault(c, 0) + 1);
        treeMap.put(d, treeMap.getOrDefault(d, 0) + 1);

        if (treeMap.size() == 1) {
            answer = 1111 * a;
        } else if (treeMap.size() == 4) {
            answer = treeMap.firstKey();
        } else if (treeMap.size() == 3) {
            for (Map.Entry<Integer, Integer> entry : treeMap.entrySet()) {
                if (entry.getValue() != 2) {
                    answer *= entry.getKey();
                }
            }
        } else {
            if (treeMap.get(treeMap.firstKey()) == 2 && treeMap.get(treeMap.lastKey()) == 2) {
                Integer first = treeMap.firstKey();
                Integer last = treeMap.lastKey();
                answer = (first + last) * Math.abs(first - last);
            } else {
                int[] array = treeMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).flatMapToInt(i -> IntStream.of(i.getKey())).toArray();
                answer = (10 * array[1] + array[0]) * (10 * array[1] + array[0]);
            }
        }
        return answer;
    }
}