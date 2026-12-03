
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign a unique group to every ungrouped item
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups;
                totalGroups++;
            }
        }

        // Step 2: Store items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Step 3: Create two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        // Step 4: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int before : beforeItems.get(i)) {

                if (group[i] == group[before]) {

                    // Dependency within the same group
                    itemGraph.get(before).add(i);
                    itemIndegree[i]++;

                } else {

                    // Dependency between different groups
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 5: Topological sort of groups
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree, totalGroups);

        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        // Step 6: Topological sort of items inside each group
        List<Integer> answer = new ArrayList<>();

        for (int currentGroup : sortedGroups) {

            List<Integer> items = groupItems.get(currentGroup);

            List<Integer> sortedItems =
                topologicalSort(itemGraph, itemIndegree, items);

            if (sortedItems.size() != items.size()) {
                return new int[0];
            }

            answer.addAll(sortedItems);
        }

        // Step 7: Convert List<Integer> into int[]
        return answer.stream()
                     .mapToInt(Integer::intValue)
                     .toArray();
    }

    // Kahn's Algorithm for Topological Sorting
    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree,
        int totalNodes) {

        List<Integer> nodes = new ArrayList<>();

        for (int i = 0; i < totalNodes; i++) {
            nodes.add(i);
        }

        return topologicalSort(graph, indegree, nodes);
    }

    // Topological sorting for selected nodes
    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree,
        List<Integer> nodes) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        // Add nodes having indegree 0
        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        while (!queue.isEmpty()) {

            int current = queue.poll();
            result.add(current);

            for (int next : graph.get(current)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
