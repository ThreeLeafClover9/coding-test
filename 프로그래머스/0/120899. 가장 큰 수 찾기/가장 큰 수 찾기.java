class Solution {
    public int[] solution(int[] array) {
        int[] answer = new int[2];
        int max = 0;
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            int num = array[i];
            if (num > max) {
                max = num;
                index = i;
            }
            
        }
        answer[0] = max;
        answer[1] = index;
        return answer;
    }
}