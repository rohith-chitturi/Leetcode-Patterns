class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long totalSum=0;
        for(long i:nums){
            totalSum+=i;
        }
        long leftsum=0;
        long min=Integer.MAX_VALUE;
        long ans=0;
        for(int i=0;i<n;i++){
            leftsum+=nums[i];
            long rightsum=totalSum-leftsum;
            long leftavg=leftsum/(i+1);
            long rightavg=(i==n-1)?0:rightsum/(n-i-1);
            long diff=Math.abs(leftavg-rightavg);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return (int) ans;
    }
}