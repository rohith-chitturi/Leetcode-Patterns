class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        Map<Integer,Integer> hm=new HashMap<>();
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<n;i++){
            int num=bulbs.get(i);
            if(!hm.containsKey(num) || hm.get(num)==0){
                hm.put(num,1);
            }else{
                hm.put(num,0);
            }
        }
        for(int num:hm.keySet()){
            if(hm.get(num)==1){
                res.add(num);
            }
        }
        Collections.sort(res);
        return res;
    }
}