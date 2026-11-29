class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        int n = accounts.size();

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        Map<String, Integer> emailMap = new HashMap<>();

        // Step 1: Union accounts having common emails
        for (int i = 0; i < n; i++) {

            List<String> account = accounts.get(i);

            for (int j = 1; j < account.size(); j++) {

                String email = account.get(j);

                if (emailMap.containsKey(email)) {
                    union(i, emailMap.get(email), parent);
                } else {
                    emailMap.put(email, i);
                }
            }
        }

        // Step 2: Group emails by their root account
        Map<Integer, TreeSet<String>> merged = new HashMap<>();

        for (String email : emailMap.keySet()) {

            int root = find(emailMap.get(email), parent);

            merged.computeIfAbsent(root, x -> new TreeSet<>())
                  .add(email);
        }

        // Step 3: Construct the answer
        List<List<String>> result = new ArrayList<>();

        for (int root : merged.keySet()) {

            List<String> list = new ArrayList<>();

            list.add(accounts.get(root).get(0));
            list.addAll(merged.get(root));

            result.add(list);
        }

        return result;
    }

    int find(int x, int[] parent) {

        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }

        return parent[x];
    }

    void union(int x, int y, int[] parent) {

        int rootX = find(x, parent);
        int rootY = find(y, parent);

        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}