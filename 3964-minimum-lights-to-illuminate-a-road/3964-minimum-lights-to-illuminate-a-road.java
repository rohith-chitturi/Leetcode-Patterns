class Solution {
    public int minLights(int[] lights) {
        // boolean[] illuminated=new boolean[lights.length];
        // for(int i=0;i<lights.length;i++){
        //     if(lights[i]>0){
        //     int L=Math.max(0,i-lights[i]);
        //     int R=Math.min(lights.length-1,i+lights[i]);
        //     for(int j=L;j<=R;j++){
        //         illuminated[j]=true;
        //     }
        //     }
        // }
        // int ans=0;
        // int count=0;
        // for(int i=0;i<lights.length;i++){
        //     if(!illuminated[i]){
        //         count++;
        //     }else{
        //         ans+=(count+2)/3;
        //         count=0;
        //     }
        // }
        // ans+=(count+2)/3;
        // return ans;
        //Optimal approach(Prefixsum+Difference Array)
        int n=lights.length;
        int[] diff=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int L=Math.max(0,i-lights[i]);
                int R=Math.min(n-1,i+lights[i]);
                diff[L]++;
                diff[R+1]--;
            }
        }
        int ans=0;
        int count=0;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=diff[i];
            if(sum==0){
                count++;
            }else{
                ans+=(count+2)/3;
                count=0;
            }
        }
        ans+=(count+2)/3;
        return ans;
    }
}