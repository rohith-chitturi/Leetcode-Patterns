class Solution {
    public int secondHighest(String s) {
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                set.add(ch-'0');
            }
        }
        int res=-1;
        int max=-1;
        for(int i:set){
            if(i>max){
                res=max;
                max=i;
            }
        }
        return res;
    }
}