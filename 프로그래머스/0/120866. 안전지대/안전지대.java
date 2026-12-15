class Solution {
    public int solution(int[][] board) {
        int answer = 0;
        for (int i = 0; i < board.length; i++) {
            outer:
            for (int j = 0; j < board[0].length; j++) {
                for (int k = -1; k <= 1; k++) {
                    for (int l = -1; l <= 1; l++) {
                        int length = i + k;
                        int height = j + l;
                        if (length < 0 || height < 0 || length == board.length || height == board[0].length) {
                            continue;
                        }
                        if (board[length][height] == 1) {
                            continue outer;
                        }
                    }
                }
                answer++;
            }
        }
        return answer;
    }
}