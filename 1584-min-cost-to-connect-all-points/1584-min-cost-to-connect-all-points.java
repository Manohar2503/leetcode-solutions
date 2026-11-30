class Solution {

    int[] parent;

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Store all possible edges
        List<int[]> edges = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int distance =
                    Math.abs(points[i][0] - points[j][0]) +
                    Math.abs(points[i][1] - points[j][1]);

                edges.add(new int[]{distance, i, j});
            }
        }

        // Sort edges by distance
        edges.sort((a, b) -> Integer.compare(a[0], b[0]));

        int cost = 0;
        int count = 0;

        // Kruskal's algorithm
        for (int[] edge : edges) {

            int weight = edge[0];
            int u = edge[1];
            int v = edge[2];

            int pu = find(u);
            int pv = find(v);

            if (pu != pv) {

                parent[pu] = pv;

                cost += weight;
                count++;

                if (count == n - 1) {
                    break;
                }
            }
        }

        return cost;
    }

    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }
}