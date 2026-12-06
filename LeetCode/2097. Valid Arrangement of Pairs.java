class Solution {
    public int[][] validArrangement(int[][] pairs) {
        //this graph one i had to take help from depseek
        // Adjacency list: start -> list of ends
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        // delta = outdegree - indegree
        Map<Integer, Integer> delta = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            delta.put(u, delta.getOrDefault(u, 0) + 1);
            delta.put(v, delta.getOrDefault(v, 0) - 1);
        }

        // Find the starting node of the Eulerian path.
        // If there is a node with outdegree - indegree == 1, start there.
        // Otherwise, the graph has an Eulerian circuit, so any node with an outgoing edge works.
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : delta.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        // Hierholzer's algorithm to build the Eulerian path.
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> ends = adj.get(u);

            if (ends != null && !ends.isEmpty()) {
                int v = ends.removeLast();
                stack.push(v);
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int n = pairs.length;
        int[][] ans = new int[n][2];
        for (int i = 0; i < n; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
}
