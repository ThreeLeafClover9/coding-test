class Solution {
    public int[] solution(int numer1, int denom1, int numer2, int denom2) {
        int[] answer = {};
        
        int numerator = (numer1 * denom2) + (numer2 * denom1);
        int denominator = denom1 * denom2;

        int gcd = getGCD(numerator, denominator);

        int reducedNum = numerator / gcd;
        int reducedDen = denominator / gcd;

        answer = new int[]{reducedNum, reducedDen};
        
        return answer;
    }
    
    public static int getGCD(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}