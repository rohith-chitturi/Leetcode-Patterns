class Solution {
    public int minDeletion(String s, int k) {
        int[] charfreq=new int[26];
        for(int i=0;i<s.length();i++){
            charfreq[s.charAt(i)-'a']++;
        }
        int distinct=0;
        for(int i=0;i<26;i++){
            if(charfreq[i]>0){
                distinct++;
            }
        }
        if(distinct<=k){
            return 0;
        }
        Arrays.sort(charfreq);
        int delete=distinct-k;
        int ans=0;
        for (int i=26-distinct;i<26-distinct+delete;i++) {
            ans+=charfreq[i];
        }
        return ans;
    }
}