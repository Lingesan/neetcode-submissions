class Solution {
    public boolean validPalindrome(String s) {
        char[] chars = s.toCharArray();
        int j = s.length() - 1;
        boolean isCharDeleted = false;
        for(int i=0;i < (chars.length + 1)/2; i++,j--){
            if(chars[i] == chars[j]){
                continue;
            } else {
                return validPalindrome(chars, i+1, j) || validPalindrome(chars, i, j -1);
            }
        }
        return true;
    }

    private boolean validPalindrome(char[] chars, int start, int end){
        int mid = (start + end + 1) /2;
        for(int i= start,j=0; i < mid;i++,j++){
            if(chars[i] == chars[end-j]){
                continue;
            }
            return false;
        }
        return true;
    }
}