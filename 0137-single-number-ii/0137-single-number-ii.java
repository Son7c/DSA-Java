class Solution {
    public int singleNumber(int[] nums) {
        long result=0;
        for(int k=0;k<=31;k++){
            int temp=1<<k;
            int c0=0,c1=0;
            for(int i:nums){
                if((temp&i)!=0) c1++;
                else c0++;
            }
            if(c1%3==1) result=result|temp;
        }
        return (int) result;
    }
}