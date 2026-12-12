class Solution {
    public int solution(int[] arr1, int[] arr2) {
        int lengthArr1 = arr1.length;
        int lengthArr2 = arr2.length;
        int arr1Sum = 0;
        int arr2Sum = 0;
        if (lengthArr1 != lengthArr2) {
            return Integer.compare(lengthArr1, lengthArr2);
        } else {
            for (int i : arr1) {
                arr1Sum += i;
            }
            for (int i : arr2) {
                arr2Sum += i;
            }
            return Integer.compare(arr1Sum, arr2Sum);
        }
    }
}