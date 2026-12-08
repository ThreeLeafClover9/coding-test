class Solution {
    public String[] solution(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            String strAfter = "";
            String str = strArr[i];
            if (i % 2 == 0) {
                for (int j = 0; j < str.length(); j++) {
                    char c = str.charAt(j);
                    strAfter += Character.toLowerCase(c);
                }
                strArr[i] = strAfter;
            } else {
                for (int j = 0; j < str.length(); j++) {
                    char c = str.charAt(j);
                    strAfter += Character.toUpperCase(c);
                }
                strArr[i] = strAfter; 
            } 
        }
        return strArr;
    }
}