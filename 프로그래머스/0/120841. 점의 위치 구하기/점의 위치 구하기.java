class Solution {
    public int solution(int[] dot) {
        boolean x = dot[0] > 0 ? true : false;
        boolean y = dot[1] > 0 ? true : false;
        if (x) {
            if (y) {
                return 1;
            } else {
                return 4;
            }
        } else {
            if (y) {
                return 2;
            } else {
                return 3;
            } 
        } 
    }
}