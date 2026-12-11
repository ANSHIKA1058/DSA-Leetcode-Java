class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int r=ranges.length;
        int c = ranges[0].length;
        HashSet<Integer> st = new HashSet<>();
        for(int i=left;i<=right;i++){
            st.add(i);

        }
        for(int i=0;i<r;i++){
            int s = ranges[i][0];
            int e = ranges[i][1];
            for(int j=s;j<=e;j++){
                st.remove(j);
            }
        }
        return st.isEmpty();
    }
}