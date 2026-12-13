class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch1=s.charAt(i);
            if(i%2==0){
                ans.append(ch1);
            }else{
            char ch2=s.charAt(i);
            ans.append(shift(s.charAt(i-1),ch2));
            }
        }
        return ans.toString();
    }
    public char shift(char ch1,char ch2){
        return (char) (ch1+(ch2-'0'));
    }
}