class Solution {

    public long gcd(long a,long b){
        return b==0?a:gcd(b,a%b);
    }

    public long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }

    public long f(long k,int a,int b,int c){
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ac=lcm(a,c);
        long abc=lcm(ab,c);

        return k/a+k/b+k/c+k/abc-k/ab-k/bc-k/ac;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long low=1,high=2*(long) 1e9;
        while(low<high){
            long mid=low+(high-low)/2;
            long curr=f(mid,a,b,c);
            if(curr>=n) {
                high=mid;
            }else{
                low=mid+1;
            }

        }
        return (int) low;
    }
}