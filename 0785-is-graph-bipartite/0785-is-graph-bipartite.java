class Solution {
    boolean res=true;
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int[] colors=new int[n];
        Arrays.fill(colors,-1);
        for(int i=0;i<n;i++){
            if(colors[i]==-1){
                dfs(graph,i,0,colors);
            }
        }
        return res;
    }
    public void dfs(int[][] graph,int node,int c,int[] colors){
        colors[node]=c;
        for(int j=0;j<graph[node].length;j++){
            int neighbor=graph[node][j];
            if(colors[neighbor]!=-1 && colors[neighbor]==c){
                res=false;
            }
            if(colors[neighbor]==-1){
                dfs(graph,neighbor,1-c,colors);
            }
        }
        return ;
    }
}