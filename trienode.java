import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    PriorityQueue<String> suggestions = new PriorityQueue<>((a, b) -> b.compareTo(a));
}

public class AutocompleteSystem {
    private TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode curr = root;
        for (char c : word.toCharArray()) {
            curr.children.putIfAbsent(c, new TrieNode());
            curr = curr.children.get(c);
            curr.suggestions.add(word);
            if (curr.suggestions.size() > 5) curr.suggestions.poll();
        }
    }

    public List<String> getSuggestions(String prefix) {
        TrieNode curr = root;
        for (char c : prefix.toCharArray()) {
            if (!curr.children.containsKey(c)) return new ArrayList<>();
            curr = curr.children.get(c);
        }
        List<String> result = new ArrayList<>(curr.suggestions);
        Collections.reverse(result);
        return result;
    }
}