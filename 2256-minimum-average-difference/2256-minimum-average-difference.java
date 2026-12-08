class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefix=new long[n];
        long[] suffix=new long[n];

        long pref=0;
        for(int i=0;i<n;i++){
            pref+=nums[i];
            prefix[i]=pref;
        }
        long suff=0;
        for(int i=n-1;i>=0;i--){
            suff+=nums[i];
            suffix[i]=suff-nums[i];
        }

        long mini=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n-1;i++){
            long a=prefix[i]/(i+1);
            long b=suffix[i]/(n-i-1);
            long diff=Math.abs(a-b);
            if(mini>diff){
                mini=diff;
                ans=i;
            }
        }
        if(prefix[n-1]/n<mini) ans=n-1;
        return ans;
    }
}