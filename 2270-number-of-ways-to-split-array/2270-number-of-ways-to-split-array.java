class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;

        long[] p = new long[n];
        long[] s = new long[n];

        p[0] = nums[0];
        s[n-1] = nums[n-1];

        for(int i=1; i<n; i++){
            p[i] = p[i-1] + nums[i];
        }

        for(int j=n-2; j>=0; j--){
            s[j] = s[j+1] + nums[j];
        }

        int c = 0;

        for(int i=0; i<n-1; i++){
            if(p[i] >= s[i+1]){
                c++;
            }
        }

        return c;
    }
}