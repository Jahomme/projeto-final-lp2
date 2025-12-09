package br.universidade.libraryapi.trie;
import br.universidade.libraryapi.annotations.InfoAutor;

import java.util.*;

@InfoAutor(nomes = {"Guilherme Higino"}, data = "07/12/2025")
public class Trie {
    private final TrieNode root = new TrieNode();

    public void insert(String key, java.util.UUID bookID) {
        TrieNode node = root;
        key = key.toLowerCase();

        for (char ch : key.toCharArray()) {
            node = node.child.computeIfAbsent(ch, c -> new TrieNode());
        }

        node.isEndOfWord = true;
        node.books.add(bookID);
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

    public boolean remove(String key, UUID bookID) {
        TrieNode node = root;
        key = key.toLowerCase();
        Deque<TrieNode> stack = new ArrayDeque<>();
        Deque<Character> chars = new ArrayDeque<>();

        for (char ch : key.toCharArray()) {
            stack.push(node);
            chars.push(ch);
            node = node.child.get(ch);
            if (node == null) {
                return false;
            }
        }

        boolean removed = node.books.remove(bookID);
        if (!removed) return false;

        if (node.books.isEmpty()) {
            node.isEndOfWord = false;
        }

        while (!stack.isEmpty()) {
            TrieNode parent = stack.pop();
            char ch = chars.pop();
            if (node.child.isEmpty() && !node.isEndOfWord) {
                parent.child.remove(ch);
                node = parent;
            } else {
                break;
            }
        }
        return true;
    }
}
