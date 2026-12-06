import java.util.*;

class Solution {
    private final Map<Integer, Deque<Integer>> adj = new HashMap<>();
    private final List<int[]> path = new ArrayList<>();
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> balance = new HashMap<>();
        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            balance.put(u, balance.getOrDefault(u, 0) + 1);
            balance.put(v, balance.getOrDefault(v, 0) - 1);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }
        dfs(start);
        int n = pairs.length;
        int[][] ans = new int[n][2];
        for (int i = 0; i < n; i++) {
            ans[i] = path.get(n - 1 - i);
        }
        return ans;
    }
    private void dfs(int u) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.removeFirst();
            dfs(v);
            path.add(new int[]{u, v});
        }
    }
}