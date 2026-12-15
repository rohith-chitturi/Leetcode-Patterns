class Solution {
    int[] x={-1,1,0,0};
    int[] y={0,0,-1,1};
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        Queue<int[]> q=new LinkedList<>();
        boolean[][] visited=new boolean[n][m];
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1 && !visited[i][j]){
                    int minrow=i;
                    int maxrow=i;
                    int mincol=j;
                    int maxcol=j;
                    q.offer(new int[]{i,j});
                    visited[i][j]=true;
                    while(!q.isEmpty()){
                        int[] current=q.poll();
                        int row=current[0];
                        int col=current[1];
                        minrow=Math.min(row,minrow);
                        maxrow=Math.max(maxrow,row);
                        mincol=Math.min(mincol,col);
                        maxcol=Math.max(maxcol,col);
                        for(int k=0;k<4;k++){
                            int r=row+x[k];
                            int c=col+y[k];
                            if(valid(r,c,m,n) && land[r][c]==1 &&!visited[r][c]){
                                visited[r][c]=true;
                                q.offer(new int[]{r,c});
                            }
                        }
                    }
                    ans.add(new int[]{minrow,mincol,maxrow,maxcol});
                }
            }
        }
        // int[][] res=new int[ans.size()][3];
        // for(int i=0;i<ans.size();i++){
        //     res[i]=ans.get(i);
        // }
        // return res;
        return ans.toArray(new int[ans.size()][]);
    }
    public boolean valid(int i,int j,int m,int n){
        if(i<0 || i>=n || j<0||j>=m){
            return false;
        }
        return true;
    }
}