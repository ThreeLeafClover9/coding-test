class Solution {
    public int solution(String myString, String pat) {
        int answer = 0;
        myString = myString.toLowerCase();
        pat = pat.toLowerCase();
        outer:
        for (int i = 0; i <= myString.length() - pat.length(); i++) {
            for (int j = 0; j < pat.length(); j++) {
                if (myString.charAt(i + j) != pat.charAt(j)) {
                    continue outer;
                }
            }
            answer = 1;
            break; 
        }
        return answer;
    }
}