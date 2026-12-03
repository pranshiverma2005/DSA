
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build both graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    // Same group: item dependency
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    // Different groups: group dependency
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of items
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree, n);

        // Topological sort of groups
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree, m);

        if (itemOrder.size() != n ||
            groupOrder.size() != m) {
            return new int[0];
        }

        // Store items according to their groups
        List<Integer>[] groupedItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupedItems[i] = new ArrayList<>();
        }

        for (int item : itemOrder) {
            groupedItems[group[item]].add(item);
        }

        // Construct final answer
        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems[g]) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topologicalSort(
        List<Integer>[] graph,
        int[] indegree,
        int size) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph[node]) {
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}
