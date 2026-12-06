class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int r= ranges.length;
        int c = ranges[0].length;
        int diff= right-left+1;
        int count=0;
        Set<Integer> st = new HashSet<>();
        for(int i=left;i<=right;i++){
            st.add(i);
        }
        for(int i=0;i<r;i++){
             int start=ranges[i][0];
             int end= ranges[i][1];
             for(int k=start;k<=end;k++){
                st.remove(k);
             }
        }
        return st.isEmpty();
    }
}