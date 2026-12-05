class Solution {
    public String solution(String my_string) {
        String[] Vowels = new String[]{"a", "e", "i", "o", "u"};
        for (String vowel : Vowels) {
            my_string = my_string.replace(vowel, "");
        }
        return my_string;
    }
}