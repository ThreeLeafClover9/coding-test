class Solution {
    public int[][] solution(int[] num_list, int n) {
        int length = num_list.length / n;
        int[][] answer = new int[length][];
        for (int i = 0; i < length; i++) {
            int[] arr = new int[n];
            for (int j = 0; j < n; j++) {
                arr[j] = num_list[(i * n) + j];
            }
            answer[i] = arr;
        }
        return answer;
    }
}