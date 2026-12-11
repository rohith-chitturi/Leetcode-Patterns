class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:nums){
            q.offer(i);
        }
        int index=1;
        while(index<k){
            q.poll();
            index++;
        }
        return q.poll();
    }
}