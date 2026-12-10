class Solution {
    public int solution(String binomial) {
        String[] split = binomial.split(" ");
        int num1 = Integer.parseInt(split[0]);
        String operator = split[1];
        int num2 = Integer.parseInt(split[2]);
        if (operator.equals("+")) {
            return num1 + num2;
        } else if (operator.equals("-")) {
            return num1 - num2;
        } else {
            return num1 * num2;
        } 
    }
}