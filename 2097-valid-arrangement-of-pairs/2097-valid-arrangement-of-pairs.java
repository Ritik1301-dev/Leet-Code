
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer, Deque<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            map.putIfAbsent(p[0], new ArrayDeque<>());
            map.get(p[0]).add(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int key : degree.keySet()) {
            if (degree.get(key) == 1) {
                start = key;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        ArrayList<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (map.containsKey(node) && !map.get(node).isEmpty()) {
                stack.push(map.get(node).poll());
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
