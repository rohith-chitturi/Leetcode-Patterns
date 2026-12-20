class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sumMin=0;
        long sumMax=0;
        Stack<Integer> minstack=new Stack<>();
        Stack<Integer> maxstack=new Stack<>();
        for(int i=0;i<=n;i++){
            while(!minstack.isEmpty() && (i==n || nums[minstack.peek()]>=nums[i])){
                int mid=minstack.pop();
                int left=minstack.isEmpty()?-1:minstack.peek();
                sumMin+=(long) nums[mid]*(mid-left)*(i-mid);
            }
            minstack.push(i);
            while(!maxstack.isEmpty() && (i==n || nums[maxstack.peek()]<=nums[i])){
                int mid=maxstack.pop();
                int left=maxstack.isEmpty()?-1:maxstack.peek();
                sumMax+=(long) nums[mid]*(mid-left)*(i-mid);
            }
            maxstack.push(i);
        }
        return sumMax-sumMin;
    }
}