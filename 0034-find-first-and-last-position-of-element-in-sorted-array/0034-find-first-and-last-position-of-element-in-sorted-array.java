class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int[] result=new int[2];
        int low=0;
        int high=n-1;
        int res=-1;
        while(low<=high){
            int guess=(low+high)/2;
            if(nums[guess]<target){
                low=guess+1;
            }else if(nums[guess]>target){
                high=guess-1;
            }else{
               res=guess;
               high=guess-1; 
            }
        }
        result[0]=res;
        low=0;
        high=n-1;
        res=-1;
        while(low<=high){
            int guess=(low+high)/2;
            if(nums[guess]<target){
                low=guess+1;
            }else if(nums[guess]>target){
                high=guess-1;
            }else{
               res=guess;
               low=guess+1; 
            }
        }
        result[1]=res;
        return result;
    }
}