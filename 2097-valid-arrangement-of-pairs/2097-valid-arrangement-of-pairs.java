class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }
        int start = pairs[0][0];
        for (int vertex : outDeg.keySet()) {
            int out = outDeg.getOrDefault(vertex, 0);
            int in = inDeg.getOrDefault(vertex, 0);
            if (out - in == 1) {
                start = vertex;
                break;
            }
        }
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.peek();

            if (adj.containsKey(u) && !adj.get(u).isEmpty()) {
                int v = adj.get(u).pollLast();
                stack.push(v);
            } else {
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
