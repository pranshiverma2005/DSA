
class Solution {
    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build directed graph
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        // Reverse the result
        Collections.reverse(result);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private void dfs(int node) {

        Stack<Integer> st = graph.get(node);

        while (st != null && !st.isEmpty()) {
            int next = st.pop();
            dfs(next);
            result.add(new int[]{node, next});
        }
    }
}
