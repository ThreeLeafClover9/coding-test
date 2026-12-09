import java.util.*;

class Solution {
    public String[] solution(String my_string) {
        List<String> list = new ArrayList<>();
        String str = "";
        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            if (c == ' ') {
                if (!str.isEmpty()) {
                    list.add(str);
                    str = "";
                }
            } else {
                str += c;
            }
        }
        if (!str.isEmpty()) {
            list.add(str);
        }
        return list.toArray(String[]::new);
    }
}