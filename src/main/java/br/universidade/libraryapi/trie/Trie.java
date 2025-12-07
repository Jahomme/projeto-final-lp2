package br.universidade.libraryapi.trie;
import java.util.*;

public class Trie {
    private final TrieNode root = new TrieNode();

    public void insert(String key, java.util.UUID livroID) {
        TrieNode node = root;
        key = key.toLowerCase();

        for (char ch : key.toCharArray()) {
            node = node.child.computeIfAbsent(ch, c -> new TrieNode());
        }

        node.isEndOfWord = true;
        node.books.add(livroID);
    }

    public List<UUID> search(String prefix) {
        TrieNode node = root;
        prefix = prefix.toLowerCase();

        for (char c : prefix.toCharArray()) {
            node = node.child.get(c);
            if (node == null) return List.of();
        }

        return collect(node);
    }

    private List<UUID> collect(TrieNode node) {
        List<UUID> results = new ArrayList<>();

        if (node.isEndOfWord) {
            results.addAll(node.books);
        }
        for (TrieNode child : node.child.values()) {
            results.addAll(collect(child));
        }
        return results;
    }
}
