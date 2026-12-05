class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        st.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
                int diff=Math.abs(ch-st.peek());
                if(diff==1||diff==25) st.pop();
                else st.push(ch);
            }
            else st.push(ch);
        }
        StringBuilder str=new StringBuilder();
        for(char ch:st) str.append(ch);
        return str.toString();
    }
}