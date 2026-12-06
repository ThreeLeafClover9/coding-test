import java.util.ArrayList;
import java.util.List;

class Solution {
    public String solution(String my_string) {
        String answer = "";
        List<Character> list = new ArrayList<>();
        for (int i = 0; i < my_string.length(); i++) {
            list.add(my_string.charAt(i));
        }
        list = list.stream().distinct().toList();
        for (Character c : list) {
            answer += c;
        }
        return answer;
    }
}