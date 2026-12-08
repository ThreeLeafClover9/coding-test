class Solution {
    public long solution(String numbers) {
        String[] strings = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
        String stringAnswer = "";
        while (numbers.length() > 0) {
            outer:
            for (int i = 3; i <= 5; i++) {
                String index = numbers.substring(0, i);
                for (int j = 0; j < strings.length; j++) {
                    if (index.equals(strings[j])) {
                        stringAnswer += j;
                        numbers = numbers.substring(i, numbers.length());
                        break outer;
                    }
                }
            }
        }
        return Long.parseLong(stringAnswer);
    }
}