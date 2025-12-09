package br.universidade.libraryapi.trie;
import br.universidade.libraryapi.annotations.InfoAutor;

import java.util.*;

@InfoAutor(nomes = {"Guilherme Higino"}, data = "07/12/2025")
public class TrieNode {
    Map<Character, TrieNode> child = new HashMap<>();
    boolean isEndOfWord;
    List<UUID> books = new ArrayList<>();
}
