class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] visited = new int[numCourses];
        int[] pathVis = new int[numCourses];

        Map<Integer, Set<Integer>> map = new HashMap<>();
        for (int[] pre : prerequisites) {
            int preq = pre[1];
            int course = pre[0];
            map.computeIfAbsent(preq, k -> new HashSet<>()).add(course);
        }

        for (int i = 0; i < numCourses; i++) {
            if (visited[i] == 0) {
                // If a cycle is found, we CANNOT finish all courses
                if (dfs(map, visited, pathVis, i)) {
                    return false;
                }
            }
        }

        // No cycles found across all components
        return true;
    }

    private boolean dfs(Map<Integer, Set<Integer>> map, int[] visited, int[] pathVis, int node) {
        visited[node] = 1;
        pathVis[node] = 1;

        // Only iterate if this node has outgoing edges
        if (map.containsKey(node)) {
            for (int next : map.get(node)) {
                if (visited[next] == 0) {
                    if (dfs(map, visited, pathVis, next)) {
                        return true;
                    }
                } else if (pathVis[next] == 1) {
                    // Node is already in the current recursion stack -> cycle detected
                    return true;
                }
            }
        }

        pathVis[node] = 0;
        return false;
    }
}
