import java.util.*;

class Solution {
    public String solution(String a, String b) {
        Stack<Integer> stackA = new Stack<>();
        for (int i = 0; i < a.length(); i++) {
            stackA.push(a.charAt(i) - '0');
        }
        Stack<Integer> stackB = new Stack<>();
        for (int i = 0; i < b.length(); i++) {
            stackB.push(b.charAt(i) - '0');
        }
        String answer = "";
        int tem = 0;
        while (!stackA.isEmpty() || !stackB.isEmpty()) {
            int popA = stackA.isEmpty() ? 0 : stackA.pop();
            int popB = stackB.isEmpty() ? 0 : stackB.pop();
            int num = popA + popB + tem;
            if (num >= 10) {
                answer += num % 10;
                tem = num / 10;
            } else {
                answer += num;
                tem = 0;
            }
        }
        if (tem != 0) {
            answer += tem;
        }
        return new StringBuilder(answer).reverse().toString();
    }
}