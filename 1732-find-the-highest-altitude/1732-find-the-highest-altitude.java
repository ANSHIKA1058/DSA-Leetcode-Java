class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int[] prefix = new int[n+1];
        prefix[0]=0;
        int max =0;
        for(int i=0;i<n;i++){
            prefix[i+1]=prefix[i]+gain[i];
            max=Math.max(max,prefix[i+1]);
        }
        
        return max;
    }
}