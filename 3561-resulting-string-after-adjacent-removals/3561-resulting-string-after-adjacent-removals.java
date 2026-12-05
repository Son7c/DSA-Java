class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        st.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()&&((ch=='a'&&st.peek()=='z')||(st.peek()=='a'&&ch=='z')||Math.abs(ch-st.peek())==1)) st.pop();
            else st.push(ch);
        }
        StringBuilder str=new StringBuilder();
        for(char ch:st) str.append(ch);
        return str.toString();
    }
}