class PrefixTree {

    private static class Node {
        Node[] children = new Node[26];
        boolean isWord;
    }

    private final Node root;

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (curr.children[i] == null) {
                curr.children[i] = new Node();
            }
            curr = curr.children[i];
        }
        curr.isWord = true;
    }

    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }

    // Returns the node reached by following s, or null if the path breaks.
    private Node find(String s) {
        Node curr = root;
        for (char c : s.toCharArray()) {
            curr = curr.children[c - 'a'];
            if (curr == null) {
                return null;
            }
        }
        return curr;
    }
}