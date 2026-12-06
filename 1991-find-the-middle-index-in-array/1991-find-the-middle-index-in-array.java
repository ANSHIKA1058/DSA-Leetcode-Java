class Solution {
    public int findMiddleIndex(int[] nums) {
         int n = nums.length;
        int[] pre = new int[n];
        int[] suff = new int[n];
        pre[0]=nums[0];
        suff[n-1]=nums[n-1];
        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]+nums[i];
        }
        for(int j=n-2;j>=0;j--){
            suff[j]=suff[j+1]+nums[j];
        }

        for(int i=0;i<n;i++){
            int l = i==0?0:pre[i-1];
            int r = i==n-1?0:suff[i+1];

            if(l==r){
                return i;
            }
        }
        return -1;
    }
}