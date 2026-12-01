class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] == x) return x;
        parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int row, int col) {
        int rootRow = find(row);
        int rootCol = find(col);

        if (rootRow != rootCol) {
            parent[rootRow] = rootCol;
        }
    }
    public int removeStones(int[][] stones) {
          parent = new int[20002];

        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        for (int[] stone : stones) {
            int row = stone[0];
            int col = stone[1] + 10001;

            union(row, col);
        }
          Set<Integer> components = new HashSet<>();

        for (int[] stone : stones) {
            components.add(find(stone[0]));
        }

        return stones.length - components.size();
    }
}