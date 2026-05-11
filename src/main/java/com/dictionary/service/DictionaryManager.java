package com.dictionary.service;

import com.dictionary.models.Word;
import java.util.*;
import java.util.stream.Collectors;

public class DictionaryManager {
    private static DictionaryManager instance;
    private final Map<String, Word> dictionary;
    private final Map<String, Integer> searchHistory;

    private DictionaryManager() {
        this.dictionary = new HashMap<>();
        this.searchHistory = new HashMap<>();
    }

    public static synchronized DictionaryManager getInstance() {
        if (instance == null) {
            instance = new DictionaryManager();
        }
        return instance;
    }

    // Add word to dictionary
    public void addWord(Word word) {
        if (word != null && !word.getTerm().isEmpty()) {
            dictionary.put(word.getTerm(), word);
        }
    }

    // Search for a word
    public Word searchWord(String term) {
        String key = term.toLowerCase().trim();
        Word word = dictionary.get(key);
        if (word != null) {
            word.incrementFrequency();
            searchHistory.put(key, searchHistory.getOrDefault(key, 0) + 1);
        }
        return word;
    }

    // Get all words
    public Collection<Word> getAllWords() {
        return new ArrayList<>(dictionary.values());
    }

    // Get sorted words (A-Z)
    public List<Word> getWordsSorted() {
        return dictionary.values().stream()
                .sorted(Comparator.comparing(Word::getTerm))
                .collect(Collectors.toList());
    }

    // Search words containing substring
    public List<Word> searchWordsContaining(String substring) {
        String search = substring.toLowerCase();
        return dictionary.values().stream()
                .filter(w -> w.getTerm().contains(search))
                .collect(Collectors.toList());
    }

    // Update word
    public boolean updateWord(String term, Word updatedWord) {
        if (dictionary.containsKey(term.toLowerCase())) {
            dictionary.put(term.toLowerCase(), updatedWord);
            return true;
        }
        return false;
    }

    // Delete word
    public boolean deleteWord(String term) {
        return dictionary.remove(term.toLowerCase()) != null;
    }

    // Get dictionary size
    public int getSize() {
        return dictionary.size();
    }

    // Get search history
    public Map<String, Integer> getSearchHistory() {
        return new HashMap<>(searchHistory);
    }

    // Get most searched words
    public List<String> getMostSearchedWords(int limit) {
        return searchHistory.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limit)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // Clear entire dictionary
    public void clearDictionary() {
        dictionary.clear();
        searchHistory.clear();
    }
}
