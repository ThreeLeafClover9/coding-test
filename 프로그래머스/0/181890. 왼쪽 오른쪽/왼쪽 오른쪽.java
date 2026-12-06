import java.util.ArrayList;
import java.util.List;

class Solution {
    public String[] solution(String[] str_list) {
        List<String> list = new ArrayList<>();
        int end = str_list.length - 1; // 0 1
        int start = 0;
        for (int i = 0; i <= end; i++) {
            String str = str_list[i];
            if (str.equals("l")) {
                end = i - 1;
                break;
            } else if (str.equals("r")) {
                start = i + 1;
                break;
            }
        }
        if (start == 0 && end == str_list.length - 1) {
            return new String[0];
        }
        for (int i = start; i <= end; i++) {
            list.add(str_list[i]);
        }
        return list.toArray(String[]::new);
    }
}