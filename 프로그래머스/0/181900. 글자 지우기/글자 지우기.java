class Solution {
    public String solution(String my_string, int[] indices) {
        StringBuilder builder = new StringBuilder(my_string);
        for (int index : indices) {
            builder.setCharAt(index, ' ');
        }
        return builder.toString().replace(" ", "");
    }
}