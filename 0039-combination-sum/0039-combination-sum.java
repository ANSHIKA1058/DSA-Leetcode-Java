class Solution {
    public List<List<Integer>> combinationSum(int[] ca, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        helper(ans,list,t,ca,0);
        return ans;
    }
    public void helper(List<List<Integer>> ans,List<Integer> list,int t,int[] ca,int idx){
        if(idx==ca.length){
            if(t==0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        if(ca[idx]<=t){
            list.add(ca[idx]);
            helper(ans,list,t-ca[idx],ca,idx);
            list.remove(list.size()-1);
        }

        helper(ans,list,t,ca,idx+1);
    }
}