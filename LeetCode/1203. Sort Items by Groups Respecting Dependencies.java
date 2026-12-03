import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign a unique group id to every ungrouped item.
        int[] gid = new int[n];
        int newM = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                gid[i] = newM++;
            } else {
                gid[i] = group[i];
            }
        }

        // Graph between groups.
        List<Integer>[] groupAdj = new ArrayList[newM];
        for (int i = 0; i < newM; i++) groupAdj[i] = new ArrayList<>();
        int[] groupIndeg = new int[newM];

        // Graph between items inside the same group.
        List<Integer>[] itemAdjSame = new ArrayList[n];
        for (int i = 0; i < n; i++) itemAdjSame[i] = new ArrayList<>();
        int[] itemIndegSame = new int[n];

        // Build both graphs.
        for (int i = 0; i < n; i++) {
            for (int pre : beforeItems.get(i)) {
                int gp = gid[pre];
                int gi = gid[i];

                if (gp != gi) {
                    groupAdj[gp].add(gi);
                    groupIndeg[gi]++;
                } else {
                    itemAdjSame[pre].add(i);
                    itemIndegSame[i]++;
                }
            }
        }

        // Topological sort of groups.
        Queue<Integer> groupQ = new ArrayDeque<>();
        for (int g = 0; g < newM; g++) {
            if (groupIndeg[g] == 0) groupQ.add(g);
        }

        List<Integer> groupOrder = new ArrayList<>();
        while (!groupQ.isEmpty()) {
            int g = groupQ.poll();
            groupOrder.add(g);

            for (int ng : groupAdj[g]) {
                if (--groupIndeg[ng] == 0) {
                    groupQ.add(ng);
                }
            }
        }

        // If not all groups were processed, there is a cycle.
        if (groupOrder.size() != newM) return new int[0];

        // Collect items by their assigned group.
        List<Integer>[] itemsInGroup = new ArrayList[newM];
        for (int i = 0; i < newM; i++) itemsInGroup[i] = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemsInGroup[gid[i]].add(i);
        }

        int[] ans = new int[n];
        int idx = 0;

        // Process groups in topological order, and topologically sort items inside each group.
        for (int g : groupOrder) {
            List<Integer> items = itemsInGroup[g];
            if (items.isEmpty()) continue;

            Queue<Integer> itemQ = new ArrayDeque<>();
            for (int item : items) {
                if (itemIndegSame[item] == 0) {
                    itemQ.add(item);
                }
            }

            int processed = 0;
            while (!itemQ.isEmpty()) {
                int u = itemQ.poll();
                ans[idx++] = u;
                processed++;

                for (int v : itemAdjSame[u]) {
                    if (--itemIndegSame[v] == 0) {
                        itemQ.add(v);
                    }
                }
            }

            // If some items in this group could not be processed, there is a cycle.
            if (processed != items.size()) return new int[0];
        }

        return ans;
    }
}
