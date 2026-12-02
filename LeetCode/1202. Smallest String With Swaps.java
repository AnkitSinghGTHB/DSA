class Solution {
    private int[] parent;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        //so ichecked with ds, apparently we union indices connected by swaps
        //then grp indices by their connected component
        //and for each component, sort its char and place them at sorted indices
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

        char[] result = s.toCharArray();

        for (List<Integer> indices : groups.values()) {
            //indices are alr in inc order cuz we iterated i frm 0 to n-1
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

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);

        if (ra != rb) {
            parent[rb] = ra;
        }
    }
}
