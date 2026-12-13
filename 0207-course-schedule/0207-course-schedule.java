class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> map = new HashMap<>();

        // 1. Build adjacency list cleanly
        for (int[] pre : prerequisites) {
            int course = pre[0];
            int prereq = pre[1];
            map.computeIfAbsent(prereq, k -> new HashSet<>()).add(course);
        }

        // 0 = unvisited, 1 = visiting (in current path), 2 = safe/visited
        int[] state = new int[numCourses];

        // 2. Check all courses for cycles
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0 && hasCycle(i, map, state)) {
                return false; // Cycle found -> cannot finish
            }
        }

        return true; // No cycles -> can finish all courses
    }

    private boolean hasCycle(int curr, Map<Integer, Set<Integer>> map, int[] state) {
        state[curr] = 1; // Mark as currently visiting

        if (map.containsKey(curr)) {
            for (int next : map.get(curr)) {
                if (state[next] == 1) {
                    return true; // Back-edge found -> cycle!
                }
                if (state[next] == 0 && hasCycle(next, map, state)) {
                    return true; // Propagate cycle up immediately
                }
            }
        }

        state[curr] = 2; // Mark as completely visited and safe
        return false;
    }
}

