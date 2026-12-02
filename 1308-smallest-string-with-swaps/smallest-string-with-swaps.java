class Solution {
    private int[] parent;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] result = new char[n];
        for (List<Integer> indices : groups.values()) {
            char[] chars = new char[indices.size()];
            for (int i = 0; i < indices.size(); i++) {
                chars[i] = s.charAt(indices.get(i));
            }
            Arrays.sort(chars);
            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars[i];
            }
        }

        return new String(result);
    }
}