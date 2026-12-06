
import java.util.*;

class Solution {

    public int[][] validArrangement(int[][] pairs) {

        // Step 1: Create adjacency list
        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        // Store outdegree - indegree
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {

            int start = pair[0];
            int end = pair[1];

            graph.putIfAbsent(start, new ArrayDeque<>());

            graph.get(start).addLast(end);

            degree.put(start, degree.getOrDefault(start, 0) + 1);
            degree.put(end, degree.getOrDefault(end, 0) - 1);
        }

        // Step 2: Find starting vertex
        int startNode = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {
                startNode = node;
                break;
            }
        }

        // Step 3: Perform Hierholzer's Algorithm
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {

            int current = stack.peek();

            if (graph.containsKey(current) &&
                !graph.get(current).isEmpty()) {

                int next = graph.get(current).removeLast();

                stack.push(next);

            } else {

                // No outgoing edges left
                path.add(stack.pop());
            }
        }

        // Step 4: Reverse the path
        Collections.reverse(path);

        // Step 5: Convert vertex path into pairs
        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            answer[i][0] = path.get(i);
            answer[i][1] = path.get(i + 1);
        }

        return answer;
    }
}
