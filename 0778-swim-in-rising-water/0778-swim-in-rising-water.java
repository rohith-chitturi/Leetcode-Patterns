class Solution {
    public int swimInWater(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int low=grid[0][0];
        int high=grid[0][0];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                high=Math.max(high,grid[i][j]);
            }
        }
        int res=0;
        while(low<=high){
            int guess=low+(high-low)/2;
            if(bfs(grid,n,m,guess)){
                res=guess;
                high=guess-1;
            }else{
                low=guess+1;
            }
        }
        return res;
    }
    public boolean bfs(int[][] a,int n,int m,int money){
        int x[]={-1,1,0,0};
        int y[]={0,0,-1,1};
        Queue<int[]> q=new LinkedList<>();
        boolean[][] vis=new boolean[n][m];
        q.offer(new int[]{0,0});
        vis[0][0]=true;
        while(!q.isEmpty()){
            int[] p=q.poll();
            int row=p[0];
            int col=p[1];
            if(row==n-1 && col==m-1){
                return true;
            }
            for(int k=0;k<4;k++){
                int r=row+x[k];
                int c=col+y[k];
                if(valid(r,c,n,m) && !vis[r][c] && money>=a[r][c]){
                    q.offer(new int[]{r,c});
                    vis[r][c]=true;
                }
            }
        }
        return false;
    }
    public boolean valid(int i,int j,int n,int m){
        if(i<0 || i>=n ||j<0 ||j>=m){
            return false;
        }
        return true;
    }
}