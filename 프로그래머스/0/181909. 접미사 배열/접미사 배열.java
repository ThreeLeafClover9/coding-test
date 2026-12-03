import java.util.ArrayList;
import java.util.List;

class Solution {
    public String[] solution(String my_string) {
        List<String> list = new ArrayList<>();
        int length = my_string.length();
        for (int i = 0; i < length; i++) {
            list.add(my_string.substring(length - i -1));
        }
        return list.stream().sorted().toArray(String[]::new);
    }
}