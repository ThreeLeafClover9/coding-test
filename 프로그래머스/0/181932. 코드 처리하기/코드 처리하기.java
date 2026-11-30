class Solution {
    public String solution(String code) {
        String answer = "";
        
        boolean mode = false;
        for (int i = 0; i < code.length(); i++) {
            char charAt = code.charAt(i);
            if (charAt == '1') {
                mode = !mode;
                continue;
            }

            boolean even = i % 2 == 0;
            if (!mode && even) {
                answer += charAt;
            }
            if (mode && !even) {
                answer += charAt;
            }
        }
        
        if (answer == "") {
            answer = "EMPTY";
        }
        
        return answer;
    }
}