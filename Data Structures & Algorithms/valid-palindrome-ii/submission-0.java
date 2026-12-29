class Solution {
    public boolean validPalindrome(String s) {
        char[] A=s.toCharArray();
        int n=A.length;
        int start=0;
        int end=n-1;

        while (start < end) {

            if (A[start] == A[end]) {
                start++;
                end--;
            } else {
                return isPalindrome(A,start,end-1) || isPalindrome(A,start+1,end);
            }
        }
        return true;
    }
        
    
    private boolean isPalindrome(char[] A, int left, int right) {

        while (left<right) {

            if (A[left]!=A[right]) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

}