class Solution {
    public int[] solution(int[] num_list) {
        int length = num_list.length;
        int[] answer = new int[length + 1];
        System.arraycopy(num_list, 0, answer, 0, length);
        int last = num_list[length - 1];
        int before = num_list[length - 2];
        if (last > before) {
            answer[length] = last - before;
        } else {
            answer[length] = last * 2;
        } 
        return answer;
    }
}