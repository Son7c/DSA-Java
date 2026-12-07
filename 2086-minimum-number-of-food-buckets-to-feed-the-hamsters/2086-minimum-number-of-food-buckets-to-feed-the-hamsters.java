class Solution {
    public int minimumBuckets(String hamsters) {
        int count=0;
        char[] ch=hamsters.toCharArray();
        int n=ch.length;
        int rightCount=0;
        for(int i=0;i<n;i++){
            if(ch[i]=='H'){
                if(i!=0&&ch[i-1]=='B') continue;
                if(i!=n-1&&ch[i+1]=='.') {
                    ch[i+1]='B';
                    rightCount++;
                }
                else if (i!=0&&ch[i-1]=='.') {
                    ch[i-1]='B';
                    rightCount++;
                }
                else return -1;
            }
        }
        int leftCount=0;
        ch=hamsters.toCharArray();
        for(int i=n-1;i>=0;i--){
            if(ch[i]=='H'){
                if(i!=n-1&&ch[i+1]=='B') continue;
                if(i!=0&&ch[i-1]=='.') {
                    ch[i-1]='B';
                    leftCount++;
                }
                else if (i!=n-1&&ch[i+1]=='.') {
                    ch[i+1]='B';
                    leftCount++;
                }
                else return -1;
            }
        }
        return Math.min(leftCount,rightCount);
    }
}