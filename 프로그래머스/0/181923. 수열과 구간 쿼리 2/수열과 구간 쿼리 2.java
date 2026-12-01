class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            int result = 1000000;
            for (int j = query[0]; j <= query[1]; j++) {
                int num = arr[j];
                if (num > query[2] && num < result) {
                    result = num;
                }
            }
            if (result == 1000000) {
                result = -1;
            }
            answer[i] = result;
        }
        return answer;
    }
}