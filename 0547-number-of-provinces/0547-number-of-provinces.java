class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        Queue<Integer> q=new LinkedList<>();
        boolean[] visited=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                q.offer(i);
                visited[i]=true;
                while(!q.isEmpty()){
                    int current=q.poll();
                    for(int j=0;j<n;j++){
                        if(isConnected[current][j]==1 && !visited[j]){
                            visited[j]=true;
                            q.offer(j);
                        }
                    }
                }
            }
        }
        return count;
    }
}