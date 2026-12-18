class Solution {
    public String removeDuplicates(String s) {
   /* /*Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }else{
                if(st.peek()==s.charAt(i)){
                    st.pop();
                    continue;
                }else{
                    st.push(s.charAt(i));
                }
            }
        }
        StringBuilder sb = new StringBuilder();

      for (char ch : st) {
         sb.append(ch);
        }

      String str = sb.toString();
      return str;
      */
      StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int len = stack.length();

            if (len > 0 && stack.charAt(len - 1) == ch) {
                stack.deleteCharAt(len - 1); // Pop
            } else {
                stack.append(ch); // Push
            }
        }

        return stack.toString();
    }
}