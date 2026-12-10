class Solution {
    int[] x={-1,1,0,0};
    int[] y={0,0,-1,1};
    public void solve(char[][] board) {
        //approach is starting 
        int n=board.length;
        int m=board[0].length;
        //first row
        for(int j=0;j<m;j++){
            if(board[0][j]=='O'){
                dfs(board,n,m,0,j);
            }
        }
        //last row
        for(int j=0;j<m;j++){
            if(board[n-1][j]=='O'){
                dfs(board,n,m,n-1,j);
            }
        }
        //first column
        for(int i=0;i<n;i++){
            if(board[i][0]=='O'){
                dfs(board,n,m,i,0);
            }
        }
        //last column
        for(int i=0;i<n;i++){
            if(board[i][m-1]=='O'){
                dfs(board,n,m,i,m-1);
            }
        }
        //replacing all # with O again
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='#'){
                    board[i][j]='O';
                }
                else if(board[i][j]=='O'){
                    board[i][j]='X';
                }
            }
        }
    }
    public void dfs(char[][] board,int n,int m,int i,int j){
        board[i][j]='#';
        //All 4 directions
        for(int k=0;k<4;k++){
            int row=i+x[k];
            int col=j+y[k];
            if(valid(row,col,m,n) && board[row][col]=='O'){
                dfs(board,n,m,row,col);
            }
        }
        return;
    }
    public boolean valid(int i,int j,int m,int n){
        if(i<0 || i>=n || j<0 || j>=m){
            return false;
        }
        return true;
    }
}