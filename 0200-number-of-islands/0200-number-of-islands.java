class Solution {
    int[] x={-1,+1,0,0};
    int[] y={0,0,-1,+1};
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int res=0;
        boolean[][] visited=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && visited[i][j]==false){
                    dfs(grid,i,j,n,m,visited);
                    res++;
                }
            }
        }
        return res;
    }
    public void dfs(char[][] grid,int i,int j,int n,int m,boolean[][] visited){
        visited[i][j]=true;
        for(int k=0;k<4;k++){
            int row=i+x[k];
            int col=j+y[k];
            if(valid(row,col,n,m) && visited[row][col]==false && grid[row][col]=='1'){
                dfs(grid,row,col,n,m,visited);
            }
        }
        return;
    }
    public boolean valid(int i,int j,int n,int m){
        if(i<0 || i>=n || j<0 ||j>=m){
            return false;
        }
        return true;
    }
}