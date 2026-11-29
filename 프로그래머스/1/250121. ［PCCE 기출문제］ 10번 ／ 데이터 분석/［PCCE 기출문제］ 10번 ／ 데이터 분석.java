import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {
        int[][] answer = {};
        
        Map<String, Integer> hashMap = Map.of(
                "code", 0,
                "date", 1,
                "maximum", 2,
                "remain", 3
        );

        Integer index = hashMap.get(ext);
        Integer sort = hashMap.get(sort_by);

        answer = Arrays.stream(data).
                filter(i -> i[index] < val_ext)
                .sorted(Comparator.comparing(i -> i[sort]))
                .toList().toArray(int[][]::new);
        
        return answer;
    }
}