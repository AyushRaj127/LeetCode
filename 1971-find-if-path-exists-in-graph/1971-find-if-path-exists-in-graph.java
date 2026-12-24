class Solution {
    private boolean dfs(int source, int destination, boolean[] vis, List<List<Integer>> adj) {
        if (source == destination) {
            return true;
        }

        vis[source] = true;

        for (int neighbour : adj.get(source)) {
            if (!vis[neighbour]) {
                if (dfs(neighbour, destination, vis, adj)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] vis = new boolean[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return dfs(source, destination, vis, adj);
    }
}