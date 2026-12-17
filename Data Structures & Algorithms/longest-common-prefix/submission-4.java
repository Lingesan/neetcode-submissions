class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder("");
        String first = strs[0];
        for(int j=0; j< first.length(); j++){

            for(int i=1;i < strs.length;i++){
                if(strs[i].length() <= j){
                    return sb.toString();
                }
                if(first.charAt(j) != strs[i].charAt(j)){
                    return sb.toString();
                }
            }
            sb.append(first.charAt(j));
        }
    return sb.toString();
    }
}