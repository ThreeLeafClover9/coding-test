class Solution {
    public int solution(int n) {
        int piece = 6;
        int mul = n * piece;
        while (piece != 0) {
            int temp = n % piece;
            n = piece;
            piece = temp;
        }
        return mul / n / 6;
    }
}