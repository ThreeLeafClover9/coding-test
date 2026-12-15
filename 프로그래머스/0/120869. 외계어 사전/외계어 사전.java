import java.util.*;

class Solution {
    public int solution(String[] spell, String[] dic) {
        int answer = 2;
        outer:
        for (String str : dic) {
            List<String> list = new ArrayList<>();
            Collections.addAll(list, spell);
            for (int i = 0; i < str.length(); i++) {
                String s = String.valueOf(str.charAt(i));
                if (list.contains(s)) {
                    list.remove(s);
                } else {
                    continue outer;
                }
            }
            if (list.isEmpty()) {
                answer = 1;
                break;
            }
        }
        return answer;
    }
}