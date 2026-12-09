class Solution {
    public int solution(int num, int k) {
        String numString = " ";
        numString += String.valueOf(num);
        String kString = String.valueOf(k);
        return numString.indexOf(kString);
    }
}