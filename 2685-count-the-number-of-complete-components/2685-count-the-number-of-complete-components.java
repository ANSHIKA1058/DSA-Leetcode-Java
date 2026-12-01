class Solution {
    public int countCompleteComponents(int n, int[][] edges) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (!vis[i]) {
                ArrayList<Integer> component = new ArrayList<>();

                dfs(i, adj, vis, component);

                int vertices = component.size();
                int edgeCount = 0;

                for (int node : component) {
                    edgeCount += adj.get(node).size();
                }

                edgeCount /= 2;

                // Complete graph condition
                if (edgeCount == vertices * (vertices - 1) / 2) {
                    count++;
                }
            }
        }

        return count;
    }

    public void dfs(int node,
                    ArrayList<ArrayList<Integer>> adj,
                    boolean[] vis,
                    ArrayList<Integer> component) {

        vis[node] = true;
        component.add(node);

        for (int neighbour : adj.get(node)) {
            if (!vis[neighbour]) {
                dfs(neighbour, adj, vis, component);
            }
        }
    }
}