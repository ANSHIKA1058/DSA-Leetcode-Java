class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] ls = new int[n];
        int[] rs = new int[n];
        ls[0]=nums[0];
        rs[n-1]=nums[n-1];

        for(int i=1;i<n;i++){
            ls[i]=ls[i-1]+nums[i];
        }
        for(int j=n-2;j>=0;j--){
            rs[j]=rs[j+1]+nums[j];
        }

        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            ans[i]=Math.abs(ls[i]-rs[i]);
        }
        return ans;
    }
}