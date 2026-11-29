class Solution {
    public int solution(String[][] board, int h, int w) {
        int answer = 0;
        
        int[] DIR = new int[]{-1, 1};
        for (int dir : DIR) {
            int num = w + dir;
            if (num >= 0 && num < board[h].length && board[h][num].equals(board[h][w])) {
                answer++;
            }
        }
        for (int dir : DIR) {
            int num = h + dir;
            if (num >= 0 && num < board.length && board[num][w].equals(board[h][w])) {
                answer++;
            }
        }
        
        return answer;
    }
}