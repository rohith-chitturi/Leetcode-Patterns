class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        //now converting from 1 based nodes to 0 based nodes
        for(int i=0;i<times.length;i++){
            int s=times[i][0]-1;
            int d=times[i][1]-1;
            int w=times[i][2];
            adj.get(s).add(new int[]{d,w});
        }
        //initializing dist array
        int[] dist=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        //min heap {dist,node}
        PriorityQueue<int[]> pq=new PriorityQueue<>(
            (a,b)->Integer.compare(a[0],b[0])
        );
        //source node conversion
        dist[k-1]=0;
        pq.add(new int[]{0,k-1});
        //Dijkstras algorithm
        while(!pq.isEmpty()){
            int[] p=pq.poll();
            int d=p[0];
            int node=p[1];
            if(d>dist[node]){
                continue;
            }
            for(int i=0;i<adj.get(node).size();i++){
                int neighbor=adj.get(node).get(i)[0];
                int weight=adj.get(node).get(i)[1];
                if(d+weight<dist[neighbor]){
                    dist[neighbor]=d+weight;
                    pq.add(new int[]{dist[neighbor],neighbor});
                }
            }
        }
        int max=0;
        for(int i=0;i<n;i++){
            if(dist[i]==Integer.MAX_VALUE){
                return -1;
            }
            max=Math.max(max,dist[i]);
        }
        return max;
    }
}