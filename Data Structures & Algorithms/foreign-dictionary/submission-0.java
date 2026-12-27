class Solution {
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> graph = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();

        for (String word : words) {
            for (char c : word.toCharArray()) {
                graph.putIfAbsent(c, new HashSet<>());
                indegree.putIfAbsent(c, 0);
            }
        }

        for (int i = 0; i < words.length - 1; i++) {
            String first = words[i], second = words[i + 1];
            int minLen = Math.min(first.length(), second.length());

            int j = 0;
            while (j < minLen && first.charAt(j) == second.charAt(j)) {
                j++;
            }

            if (j == minLen) {
                // One word is a prefix of the other: the shorter must come first
                if (first.length() > second.length()) return "";
                continue;
            }

            char a = first.charAt(j), b = second.charAt(j);
            // add() returns false for a duplicate edge, so in-degree isn't double counted
            if (graph.get(a).add(b)) {
                indegree.merge(b, 1, Integer::sum);
            }
        }

        Queue<Character> queue = new ArrayDeque<>();
        for (char c : indegree.keySet()) {
            if (indegree.get(c) == 0) queue.offer(c);
        }

        StringBuilder order = new StringBuilder();
        while (!queue.isEmpty()) {
            char c = queue.poll();
            order.append(c);
            for (char next : graph.get(c)) {
                if (indegree.merge(next, -1, Integer::sum) == 0) {
                    queue.offer(next);
                }
            }
        }

        // Fewer letters than expected means there was a cycle
        return order.length() == graph.size() ? order.toString() : "";
    }
}