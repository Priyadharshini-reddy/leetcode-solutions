import java.util.*;

class Solution {
    int[] parent;

    int find(int a) {
        if (parent[a] == a) {
            return a;
        }

        parent[a] = find(parent[a]);
        return parent[a];
    }

    void union(int x, int y) {
        int r1 = find(x);
        int r2 = find(y);

        if (r1 != r2) {
            parent[r1] = r2;
        }
    }

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;

        parent = new int[n];

        List<int[]> edges = new ArrayList<>();
        int totalCost = 0;

        // Generate edges
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                int distance = Math.abs(points[i][0] - points[j][0])
                             + Math.abs(points[i][1] - points[j][1]);

                edges.add(new int[]{distance, i, j});
            }
        }

        // Sort by distance
        edges.sort((a, b) -> Integer.compare(a[0], b[0]));

        // Initialize parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Process edges
        for (int[] arr : edges) {
            int distance = arr[0];
            int a = arr[1];
            int b = arr[2];

            if (find(a) != find(b)) {
                union(a, b);
                totalCost += distance;
            }
        }

        return totalCost;
    }
}