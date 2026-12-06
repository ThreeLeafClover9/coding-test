class Solution {
    public int solution(String s) {
        int answer = 0;
        String[] list = s.split(" ");
        int before = 0;
        for (String str : list) {
            if (str.equals("Z")) {
                answer -= before;
            } else {
                Integer num = Integer.valueOf(str);
                answer += num;
                before = num;
            }
        }
        return answer;
    }
}