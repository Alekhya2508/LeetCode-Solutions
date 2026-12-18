class Solution {
    public String decodeString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch!=']'){
                st.push(ch);
            }else{
                StringBuilder sb=new StringBuilder();
                while(!st.isEmpty() && st.peek()!='['){
                    sb.insert(0,st.pop());
                }
                st.pop();
                StringBuilder num=new StringBuilder();
                while(!st.isEmpty() && Character.isDigit(st.peek())){
                    num.insert(0,st.pop());
                }
                StringBuilder res=new StringBuilder();
                int n=Integer.parseInt(num.toString());
                for(int j=0;j<n;j++){
                    res.append(sb);
                }
                for(char c:res.toString().toCharArray()){
                   st.push(c);
                }
            }
        }
        StringBuilder  ans=new StringBuilder();
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}