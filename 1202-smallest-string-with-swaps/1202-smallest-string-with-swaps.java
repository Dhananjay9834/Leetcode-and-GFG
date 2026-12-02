
class Solution {

    int[] parent;

    public int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if(rootA != rootB) {
            parent[rootA] = rootB;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 1: Connect indices
        for(List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Step 2: Group characters
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 3: Build smallest string
        StringBuilder ans = new StringBuilder();

        for(int i = 0; i < n; i++) {
            int root = find(i);

            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }
}
