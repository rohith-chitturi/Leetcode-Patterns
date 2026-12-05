class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!st.isEmpty() && isConsecutive(st.peek(),ch)){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:st){
            sb.append(ch);
        }
        return sb.toString();
    }
    public boolean isConsecutive(char a,char b){
        int diff=Math.abs(a-b);
        return diff!=1 || diff==25;
    }
}