class Solution {
    private int[] parent;
    private int[] size;
    //deepseek helped me reach this solution, i was making some dumb mistakes
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int q = requests.length;
        boolean[] ans = new boolean[q];

        for (int i = 0; i < q; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int ru = find(u);
            int rv = find(v);

            // Already in the same component → request is successful.
            if (ru == rv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check whether merging ru and rv would place any restricted pair
            // into the same connected component.
            for (int[] r : restrictions) {
                int a = r[0];
                int b = r[1];

                int ra = find(a);
                int rb = find(b);

                if ((ra == ru && rb == rv) || (ra == rv && rb == ru)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(ru, rv);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        if (size[a] < size[b]) {
            int tmp = a;
            a = b;
            b = tmp;
        }
        parent[b] = a;
        size[a] += size[b];
    }
}
