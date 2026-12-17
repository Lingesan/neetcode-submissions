class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        int j = 0;
        for(; j< first.length(); j++){
            for(int i=1;i < strs.length;i++){
                if(strs[i].length() <= j){
                    return first.substring(0, j);
                }
                if(first.charAt(j) != strs[i].charAt(j)){
                    return first.substring(0, j);
                }
            }
        }
    return first.substring(0, j);
    }
}