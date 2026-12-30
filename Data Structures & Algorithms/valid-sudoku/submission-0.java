class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i < 9; i++){
            if(hasDuplicates(board[i])){
                return false;
            }
        }
        for(int i=0; i < 9; i++){
            char[] arr = new char[]{ board[0][i], 
            board[1][i],board[2][i],board[3][i],
            board[4][i],board[5][i],board[6][i],
            board[7][i],board[8][i] };

            if(hasDuplicates(arr)){
                return false;
            }
        }
        for(int i=0; i< 3;i++){
            for(int j=0; j<3;j++){
                char arr[] = new char[]{
                    board[i*3][j*3],board[i*3][j*3 + 1],board[i*3][j*3 + 2],
                    board[i*3 + 1][j*3],board[i*3 + 1][j*3 + 1],board[i*3 + 1][j*3 + 2],
                    board[i*3 + 2][j*3],board[i*3 + 2][j*3 + 1],board[i*3 + 2][j*3 + 2],
                };
                if(hasDuplicates(arr)){
                    return false;
                }
            }

        }
        return true;
    }

    private boolean hasDuplicates(char[] arr){
        Set<Character> set = new HashSet<>();
        for(char ch: arr){
            if(ch == '.'){
                continue;
            }
            if(set.contains(ch)){
                return true;
            }
            set.add(ch);
        }
        return false;
    }
}
