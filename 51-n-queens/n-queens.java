class Solution {
    List<List<String>> ans = new ArrayList<>();
    char[][] board;
    public List<List<String>> solveNQueens(int n) {
        board = new char[n][n];

        for(int i=0; i < n; i++){
            for(int j=0; j < n; j++){
                board[i][j] = '.';
            }
        }


        nqueen(0, n);
        return ans;
    }
    
    void nqueen(int row, int n){
        if(row ==n){
            ans.add(constructBoard());
            return;
        }
        
        for(int col=0; col<n; col++){
            if(isSafe(row, col, n)){
                board[row][col] = 'Q';
                nqueen(row+1, n);
                board[row][col] = '.';
            }
        }
    }

    boolean isSafe(int row, int col, int n){
        for(int j=0; j<n; j++){
            if(board[row][j]=='Q'){
                return false;
            }
        }

        for(int i=0; i<n; i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }

        for(int i=row, j=col; i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        for(int i=row, j=col; i>=0 && j<n; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;
    }
    List<String> constructBoard() {
        List<String> temp = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            temp.add(new String(board[i]));
        }
        return temp;
    }
}