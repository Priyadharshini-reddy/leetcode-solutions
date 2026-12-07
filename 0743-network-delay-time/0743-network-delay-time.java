class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] time : times) {
            adj.get(time[0]).add(new int[]{time[1], time[2]});
        }

        int[] dist = new int[n + 1];
        boolean[] visited = new boolean[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        List<Integer> pending = new ArrayList<>();
        pending.add(k);

        while (!pending.isEmpty()) {

            // Find the pending vertex with minimum distance
            int minIndex = -1;

            for (int i = 0; i < pending.size(); i++) {
                int v = pending.get(i);

                if (minIndex == -1 ||
                    dist[v] < dist[pending.get(minIndex)]) {
                    minIndex = i;
                }
            }

            int u = pending.remove(minIndex);

            if (visited[u]) continue;

            visited[u] = true;

            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int w = edge[1];

                if (!visited[v] && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;

                    if (!pending.contains(v)) {
                        pending.add(v);
                    }
                }
            }
        }

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}