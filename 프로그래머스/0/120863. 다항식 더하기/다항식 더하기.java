class Solution {
    public String solution(String polynomial) {
        String answer = "";
        String[] split = polynomial.split(" ");
        int var = 0;
        int con = 0;
        for (int i = 0; i < split.length; i += 2) {
            String str = split[i];
            if (str.contains("x")) {
                if (str.length() == 1) {
                    var += 1;
                } else {
                    var += Integer.parseInt(str.substring(0, str.length() - 1));
                }
            } else {
                con += Integer.parseInt(str);
            }
        }
        if (var > 0) {
            if (var == 1) {
                answer += "x";
            } else {
                answer += var + "x";
            } 
        }
        if (con > 0) {
            if (!answer.isEmpty()) {
                answer += " + ";
            }
            answer += con;
        }
        return answer;
    }
}