class Solution {
    public int solution(int[][] dots) {
        int[] start = dots[0];
        int[] end = dots[0];
        for (int i = 1; i < dots.length; i++) {
            if (start[0] != dots[i][0] && start[1] != dots[i][1]) {
                end = dots[i];
            }
        }
        return Math.abs((end[0] - start[0]) * (end[1] - start[1]));
    }
}