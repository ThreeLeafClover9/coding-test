import java.util.*;

class Solution {
    public String[] solution(String myString) {
        String[] split = myString.split("x");
        List<String> list = new ArrayList<>();
        for (String str : split) {
            if (!str.isEmpty()) {
                list.add(str);
            }
        }
        return list.stream().sorted().toArray(String[]::new);
    }
}