import java.util.Arrays;

class Solution {
    public String solution(String my_string) {
        int length = my_string.length();
        Character[] arr = new Character[length];
        for (int i = 0; i < length; i++) {
            arr[i] = Character.toLowerCase(my_string.charAt(i));
        }
        Arrays.sort(arr);
        String answer = "";
        for (Character c : arr) {
            answer += c;
        }
        return answer;
    }
}