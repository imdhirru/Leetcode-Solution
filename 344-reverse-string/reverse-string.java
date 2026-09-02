class Solution {
    static void swapArr(char[] arr,int left, int right){
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while(left < right){
            swapArr(s,left,right);
            left++;
            right--;
        }
    }
}