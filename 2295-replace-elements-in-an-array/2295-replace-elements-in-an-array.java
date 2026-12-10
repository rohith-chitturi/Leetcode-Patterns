class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int x=operations[i][0];
            int index=map.get(x);
            nums[index]=operations[i][1];
            map.remove(x);
            map.put(operations[i][1],index);
        }
        return nums;
    }
}