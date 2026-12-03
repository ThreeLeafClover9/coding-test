import java.util.ArrayList;
import java.util.List;

class Solution {
    public int solution(String my_string, String is_suffix) {
        List<String> list = new ArrayList<>();
        int length = my_string.length();
        for (int i = 0; i < length; i++) {
            list.add(my_string.substring(length - i -1));
        }
        for (String str : list) {
            if (str.equals(is_suffix)) {
                return 1;
            }
        }
        return 0;
    }
}