class Solution {
    int count=0;
    int total=0;
    public int uniquePathsIII(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int sr=0;
        int sc=0;
        boolean[][] vis = new boolean[m][n];

        for(int i=0;i<m;i++){
            for(int j =0;j<n;j++){
                if(grid[i][j]!=-1){
                    total++;
                }
                if(grid[i][j]==1){
                    sr=i;
                    sc=j;
                }
            }
        }
        dfs(grid,vis,sr,sc,1);
        return count;
    }

    public void dfs(int[][] grid,boolean[][] vis,int r, int c, int steps){

        int m = grid.length;
           int n = grid[0].length;

           if(r<0 || c<0 || r>=m || c>=n || grid[r][c]==-1 || vis[r][c]){
            return;
           }

           if(grid[r][c]==2){
            if(steps==total){
                count++; 
            }
              return;
           }

           vis[r][c]=true;


           dfs(grid,vis,r+1,c,steps+1);
           dfs(grid,vis,r-1,c,steps+1);
           dfs(grid,vis,r,c+1,steps+1);
           dfs(grid,vis,r,c-1,steps+1);

           vis[r][c]=false;

    }
}