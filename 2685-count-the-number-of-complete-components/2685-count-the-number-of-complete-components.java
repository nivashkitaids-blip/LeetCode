class Solution {
    private boolean bfsGraph(ArrayList<ArrayList<Integer>> adj, int start, boolean[] vis) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        vis[start] = true;

        int vertexCount = 0;
        int degreeSum = 0;

        while (!q.isEmpty()) {
            int curr = q.poll();
            vertexCount++;
            // Add the number of edges connected to the current vertex
            degreeSum += adj.get(curr).size();

            for (int neighbor : adj.get(curr)) {
                if (!vis[neighbor]) {
                    vis[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }

        // In an undirected graph, sum of degrees = 2 * number of edges
        int edgeCount = degreeSum / 2;

        // Check if the component forms a complete graph
        return edgeCount == (vertexCount * (vertexCount - 1)) / 2;
    }

    public int countCompleteComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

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
                if (bfsGraph(adj, i, vis)) {
                    count++;
                }
            }
        }

        return count;
    }
}