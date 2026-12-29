class Solution {
    public int minAddToMakeValid(String s) {
       /* int close=0;
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
                if(s.charAt(i)==')'){
                   if(!st.isEmpty() && st.peek()=='('){
                     st.pop();
                   }else{
                    close++;
                   }
                }else{
                    st.push(s.charAt(i));
                }
        }
        return (st.size()+close);*/
        // space optimization
        int close=0;
        int open=0;
        for(int i=0;i<s.length();i++){
                if(s.charAt(i)==')'){
                   if(open>0){
                     open--;
                   }else{
                    close++;
                   }
                }else{
                   open++;
                }
        }
        return (open+close);
    }
}