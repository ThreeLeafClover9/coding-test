import java.util.Arrays;

class Solution {
    public int solution(int[] mats, String[][] park) {
        Arrays.sort(mats);
        int answer = -1;
        for (int mat : mats) {
            for (int i = 0; i <= park.length - mat; i++) {
                inner:
                for (int j = 0; j <= park[0].length - mat; j++) {
                    if (park[i][j].equals("-1")) {
                        for (int k = i; k < i + mat; k++) {
                            for (int l = j; l < j + mat; l++) {
                                if (!park[k][l].equals("-1")) {
                                    continue inner;
                                }
                            }
                        }
                        answer = mat;
                    }
                }
            }
        }
        return answer;
    }
}