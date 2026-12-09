class Solution {
    public String[] solution(String[] quiz) {
        int length = quiz.length;
        String[] answer = new String[length];
        for (int i = 0; i < length; i++) {
            String str = quiz[i];
            String[] split = str.split(" ");
            int num1 = Integer.parseInt(split[0]);
            String operator = split[1];
            int num2 = Integer.parseInt(split[2]);
            int num3 = Integer.parseInt(split[4]);
            if (operator.equals("+")) {
                if (num1 + num2 == num3) {
                    answer[i] = "O";
                } else {
                    answer[i] = "X";
                }
            } else {
                if (num1 - num2 == num3) {
                    answer[i] = "O";
                } else {
                    answer[i] = "X";
                } 
            } 
        }
        return answer;
    }
}