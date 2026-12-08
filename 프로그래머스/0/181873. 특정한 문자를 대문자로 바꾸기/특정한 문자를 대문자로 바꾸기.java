class Solution {
    public String solution(String my_string, String alp) {
        char upperCase = Character.toUpperCase(alp.charAt(0));
        return my_string.replaceAll(alp, String.valueOf(upperCase));
    }
}