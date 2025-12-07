package br.universidade.libraryapi.trie;
import java.util.*;

public class TrieNode {
    Map<Character, TrieNode> child = new HashMap<>();
    boolean isEndOfWord;
    List<UUID> books = new ArrayList<>();
}
