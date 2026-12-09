class Solution {
    public String solution(String myString, String pat) {
        int patLength = pat.length();
        int index = 0;
        outer:
        for (int i = myString.length() - patLength; i >= 0; i--) {
            for (int j = 0; j < patLength; j++) {
                if (myString.charAt(i + j) != pat.charAt(j)) {
                    continue outer;
                }
            }
            index = i;
            break; 
        }
        return myString.substring(0, index + patLength);
    }
}