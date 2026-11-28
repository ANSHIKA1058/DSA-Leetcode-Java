class Solution {
    public void solveSudoku(char[][] board) {
        char[][] grid = new char[9][9];

        solve(grid,board,0,0);

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                board[i][j]=grid[i][j];
            }
        }
        
    }

    public void solve(char[][] grid, char[][] board, int r, int c){
        if(r==9){
            for(int i=0;i<9;i++){
                for(int j=0;j<9;j++){
                    grid[i][j]=board[i][j];
                }
            }
            return;
        }


        if(board[r][c]!='.'){
            if(c!=8){
                solve(grid,board,r,c+1);
            }else{
                solve(grid,board,r+1,0);
            }
        }
        else{
            for(char ch='1';ch<='9';ch++){
                if(isValid(board,ch,r,c)){
                    board[r][c]=ch;
                    if(c!=8){
                        solve(grid,board,r,c+1);
                    }else{
                        solve(grid,board,r+1,0);
                    }
                    board[r][c]='.';
                }
            }
        }

    }

    public boolean isValid(char[][] board,char ch, int r, int c){

        //row
        for(int i=0;i<9;i++){
            if(board[r][i]==ch){
                return false;
            }
        }

        //col
        for(int j=0;j<9;j++){
            if(board[j][c]==ch){
                return false;
            }
        }

        //3*3
        int i=r/3;
        int j =c/3;
        i*=3;
        j*=3;

        for(int ro=i;ro<i+3;ro++){
            for(int co=j;co<j+3;co++){
                if(board[ro][co]==ch){
                    return false;
                }
            }
        }
        return true;

    }
}