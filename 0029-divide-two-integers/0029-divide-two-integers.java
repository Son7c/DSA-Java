class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        if(dividend==divisor) return 1;
        int sign=1;
        if((dividend>0&&divisor<0)||(dividend<0&&divisor>0)) sign=-1;

        long n=Math.abs((long)dividend),d=Math.abs((long)divisor);

        long count=0;
        while(n>=d){
            int pow=0;
            while(n>=d<<pow+1){
                pow++;
            }
            n=n-(d<<pow);
            count+=1L<<pow;
        }
        if(count==1<<31&&sign==-1) return Integer.MIN_VALUE;
        if(count==1<<31&&sign==1) return Integer.MAX_VALUE;
        return sign==-1?-(int)count:(int)count;
    }
}