class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        sb.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);
            int len=sb.length();
            if(len>0){
                int diff=Math.abs(ch-sb.charAt(len-1));
                if(diff==1||diff==25) sb.deleteCharAt(len-1);
                else sb.append(ch);
            }
            else sb.append(ch);
        }
        return sb.toString();
    }
}