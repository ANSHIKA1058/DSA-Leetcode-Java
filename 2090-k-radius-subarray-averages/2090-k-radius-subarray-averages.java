class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n];
        long[] prefix = new long[n];
         Arrays.fill(ans, -1);
        prefix[0]=nums[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
       
        for(int i=k;i<n-k;i++){
            int l = i-k;
            int r= i+k;
             long sum;
            if(l==0){
                sum=prefix[r];
            }else{
                sum=prefix[r]-prefix[l-1];
            }
            ans[i]=(int)(sum/(2*k+1));
        }
        return ans;
    }
}