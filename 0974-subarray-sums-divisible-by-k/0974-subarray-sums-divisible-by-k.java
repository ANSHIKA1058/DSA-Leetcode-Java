class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        int n = nums.length;
        int count=0;
        int sum=0;
        mp.put(0,1);
        for(int i=0;i<n;i++){
            sum+=nums[i];
            int toFind=sum%k;
            if(toFind<0){
                toFind+=k;
            }
            if(mp.containsKey(toFind)){
                count+=mp.get(toFind);
            }
            mp.put(toFind,mp.getOrDefault(toFind,0)+1);
        }
        return count;
    }
}