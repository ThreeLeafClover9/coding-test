class Solution {
    public String solution(String myString) {
        myString = myString.replaceAll("a", "A");
        String answer = "";
        for (int i = 0; i < myString.length(); i++) {
            char c = myString.charAt(i);
            if (c != 'A' && Character.isUpperCase(c)) {
                answer += Character.toLowerCase(c);
            } else {
                answer += c;
            } 
        }
        return answer;
    }
}