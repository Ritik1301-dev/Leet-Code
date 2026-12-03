
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique group IDs to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[m];

        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[i] == group[prev]) {
                    itemGraph[prev].add(i);
                    itemDegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        // Sort groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupDegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        int[] ans = new int[n];
        int index = 0;

        // Sort items within each group
        for (int g : groupOrder) {

            List<Integer> items = groupItems[g];

            List<Integer> itemOrder =
                topoSortItems(itemGraph, itemDegree, items);

            if (itemOrder.size() != items.size()) {
                return new int[0];
            }

            for (int item : itemOrder) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(
        List<Integer>[] graph, int[] degree, int size) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (degree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {
                degree[next]--;

                if (degree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }

    private List<Integer> topoSortItems(
        List<Integer>[] graph, int[] degree, List<Integer> items) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (degree[item] == 0) {
                q.offer(item);
            }
        }

        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);

            for (int next : graph[node]) {
                degree[next]--;

                if (degree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}
