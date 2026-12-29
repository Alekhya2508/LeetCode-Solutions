class Solution {
    public int minLength(String s) {
         Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch2=s.charAt(i);
            if(!st.isEmpty()){
                char ch1=st.peek();
                if((ch1=='A' && ch2=='B')||(ch1=='C' && ch2=='D')){
                    st.pop();
                }else{
                    st.push(ch2);
                }
            }else{
                st.push(ch2);
            }
        }
        return st.size();
    }
}