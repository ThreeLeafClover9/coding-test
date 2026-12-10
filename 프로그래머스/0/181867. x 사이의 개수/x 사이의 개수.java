import java.util.*;

class Solution {
    public int[] solution(String myString) {
        List<String> list = new ArrayList<>();
        String str = "";
        for (int i = 0; i < myString.length(); i++) {
            char c = myString.charAt(i);
            if (c != 'x') {
                str += c;
            } else {
                list.add(str);
                str = "";
            }
        }
        list.add(str);
        int size = list.size();
        int[] answer = new int[size];
        for (int i = 0; i < size; i++) {
            answer[i] = list.get(i).length();
        }
        return answer;
    }
}