class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
                char num = board[i][j];
                board[i][j]='.';
                if(!isValid(num,board,i,j)) return false;
                board[i][j]=num;

            }
        }
        return true;
    }
    public boolean isValid(char ch,char[][] board,int r, int c){
        for(int i=0;i<9;i++){
            if(board[r][i]==ch){
                return false;
            }
        }

         for(int j=0;j<9;j++){
            if(board[j][c]==ch){
                return false;
            }
        }


        int i = r/3;
        int j = c/3;
        i*=3;
        j*=3;

        for(int row=i;row<i+3;row++){
            for(int co=j;co<j+3;co++){
            
            if(board[row][co]==ch){
                return false;
            }
        
            }
        }

        return true;

    }
}