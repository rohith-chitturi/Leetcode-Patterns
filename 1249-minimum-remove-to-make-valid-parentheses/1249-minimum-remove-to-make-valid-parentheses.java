class Solution {
    public String minRemoveToMakeValid(String s) {
        int n=s.length();
        Stack<Integer> st=new Stack<>();
        Set<Integer> removeinvalid=new HashSet<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(i);
            }
            else if(ch==')'){
                if(!st.isEmpty()){
                    st.pop();
                }else{
                    removeinvalid.add(i);
                }
            }
        }
        while(!st.isEmpty()){
            removeinvalid.add(st.pop());
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            if(!removeinvalid.contains(i)){
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }
}