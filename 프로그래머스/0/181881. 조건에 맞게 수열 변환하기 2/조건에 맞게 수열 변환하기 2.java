class Solution {
    public int solution(int[] arr) {
        int answer = 0;
        boolean change = true;
        while (change) {
            change = false;
            for (int i = 0; i < arr.length; i++) {
                int num = arr[i];
                boolean even = num % 2 == 0;
                if (num >= 50 && even) {
                    int result = num / 2;
                    if (arr[i] != result) {
                        arr[i] = result;
                        change = true;
                    }
                } else if (num < 50 && !even) {
                    int result = num * 2 + 1;
                    if (arr[i] != result) {
                        arr[i] = result;
                        change = true;
                    }
                }
            }
            answer++;
        }
        return answer - 1;
    }
}