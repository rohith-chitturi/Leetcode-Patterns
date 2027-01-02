class Solution {
    public int swimInWater(int[][] grid) {
    //     int n=grid.length;
    //     int m=grid[0].length;
    //     int low=grid[0][0];
    //     int high=grid[0][0];
    //     for(int i=0;i<n;i++){
    //         for(int j=0;j<m;j++){
    //             high=Math.max(high,grid[i][j]);
    //         }
    //     }
    //     int res=0;
    //     while(low<=high){
    //         int guess=low+(high-low)/2;
    //         if(bfs(grid,n,m,guess)){
    //             res=guess;
    //             high=guess-1;
    //         }else{
    //             low=guess+1;
    //         }
    //     }
    //     return res;
    // }
    // public boolean bfs(int[][] a,int n,int m,int money){
    //     int x[]={-1,1,0,0};
    //     int y[]={0,0,-1,1};
    //     Queue<int[]> q=new LinkedList<>();
    //     boolean[][] vis=new boolean[n][m];
    //     q.offer(new int[]{0,0});
    //     vis[0][0]=true;
    //     while(!q.isEmpty()){
    //         int[] p=q.poll();
    //         int row=p[0];
    //         int col=p[1];
    //         if(row==n-1 && col==m-1){
    //             return true;
    //         }
    //         for(int k=0;k<4;k++){
    //             int r=row+x[k];
    //             int c=col+y[k];
    //             if(valid(r,c,n,m) && !vis[r][c] && money>=a[r][c]){
    //                 q.offer(new int[]{r,c});
    //                 vis[r][c]=true;
    //             }
    //         }
    //     }
    //     return false;
    // }
    //Optimised Dijkstras algorithm
    int n=grid.length;
    int m=grid[0].length;
    PriorityQueue<int[][]> pq=new PriorityQueue<>(
        (a,b)->Integer.compare(a[0][0],b[0][0])
    );
    int[][] res=new int[n][m];
    for(int i=0;i<n;i++){
        Arrays.fill(res[i],Integer.MAX_VALUE);
    }
    pq.add(new int[][] {{grid[0][0]},{0,0}});
    res[0][0]=grid[0][0];
    while(!pq.isEmpty()){
        int[][] p=pq.poll();
        int money=p[0][0];
        int row=p[1][0];
        int col=p[1][1];
        if(money>res[row][col]){
            continue;
        }
        int[] x={-1,1,0,0};
        int[] y={0,0,-1,1};
        for(int k=0;k<4;k++){
            int r=row+x[k];
            int c=col+y[k];
            if(!valid(r,c,n,m)){
                continue;
            }
            int newmoney=Math.max(money,grid[r][c]);
            if(newmoney<res[r][c]){
                res[r][c]=newmoney;
                pq.add(new int[][]{{newmoney},{r,c}});
            }
        }
    }
    return res[n-1][m-1];
}
    public boolean valid(int i,int j,int n,int m){
        if(i<0 || i>=n ||j<0 ||j>=m){
            return false;
        }
        return true;
    }
}