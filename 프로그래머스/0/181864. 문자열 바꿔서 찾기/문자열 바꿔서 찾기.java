class Solution {
    public int solution(String myString, String pat) {
        String str = "";
        for (int i = 0; i < myString.length(); i++) {
            char c = myString.charAt(i);
            if (c == 'A') {
                str += "B";
            } else {
                str += "A";
            } 
        }
        return str.indexOf(pat) >= 0 ? 1 : 0;
    }
}