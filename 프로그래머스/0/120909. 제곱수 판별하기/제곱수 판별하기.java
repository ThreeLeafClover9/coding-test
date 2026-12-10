class Solution {
    public int solution(int n) {
        double sqrt = Math.sqrt(n);
        return sqrt == Math.floor(sqrt) ? 1 : 2;
    }
}