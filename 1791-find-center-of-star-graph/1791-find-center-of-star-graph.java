class Solution {
    public int findCenter(int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= edges.length + 1; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        for (int i = 0; i < adj.size(); i++) {
            if (adj.get(i).size() == edges.length) {
                return i;
            }
        }

        return 0;
    }
}