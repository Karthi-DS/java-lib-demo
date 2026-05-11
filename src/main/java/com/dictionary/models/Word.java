package com.dictionary.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Word Class - Design Principle: Encapsulation
 * 
 * TERMINOLOGY (100+ words):
 * 
 * Encapsulation: The bundling of data (variables) and methods into a single unit (class) while hiding
 * internal implementation details from the outside world. This provides security, maintainability, and
 * allows the internal implementation to change without affecting external code. It enforces access control
 * through public, private, and protected modifiers, creating a well-defined interface for object interaction.
 * 
 * Immutability: The quality of being unchangeable. Once an object is created, its state cannot be modified.
 * This concept enhances thread safety, improves predictability, and reduces bugs. Immutable objects are
 * inherently thread-safe and can be freely shared among threads without synchronization. Creating new instances
 * instead of modifying existing ones follows functional programming principles. Collections of immutable objects
 * are also safer, making code more reliable and easier to reason about in concurrent environments.
 * 
 * Serialization: The process of converting an object's state into a sequence of bytes that can be stored
 * or transmitted over a network. This allows objects to be persisted to disk or sent across systems. The
 * Serializable interface marks classes as serializable. Deserialization reverses this process, reconstructing
 * the original object from the byte stream. This is crucial for saving application state, enabling caching,
 * and distributed computing. Proper serialization handling prevents data corruption and maintains object integrity.
 * 
 * Getter Methods: Methods that provide controlled read-only access to private variables. They encapsulate
 * the internal representation and allow validation during retrieval. Getters enable lazy loading, computed
 * properties, and provide a clear API contract. They're essential for maintaining the object's internal invariants
 * and provide a single point where field access logic can be centralized, making future modifications easier.
 * 
 * Mutator: A method that modifies the state of an object. Setters control how external code can change
 * object state, allowing validation and side effects. This differs from direct field assignment because
 * it provides a controlled interface. Proper mutators ensure object consistency, prevent invalid states,
 * and allow derived properties to be updated. In immutable designs, mutators are avoided or create new objects.
 */
public class Word implements Serializable, Comparable<Word> {
    private static final long serialVersionUID = 1L;
    
    private String term;
    private List<String> meanings;
    private String etymology;
    private String example;
    private int frequency;

    // Constructor with primary term
    public Word(String term) {
        this.term = term.toLowerCase().trim();
        this.meanings = new ArrayList<>();
        this.frequency = 0;
    }

    // Full constructor
    public Word(String term, String etymology, String example) {
        this.term = term.toLowerCase().trim();
        this.meanings = new ArrayList<>();
        this.etymology = etymology;
        this.example = example;
        this.frequency = 0;
    }

    // Compatibility constructor for legacy data containing part-of-speech metadata
    public Word(String term, String ignoredPartOfSpeech, String etymology, String example) {
        this(term, etymology, example);
    }

    // Getter for term
    public String getTerm() {
        return term;
    }

    // Getter for meanings
    public List<String> getMeanings() {
        return new ArrayList<>(meanings);
    }

    // Add meaning to the word
    public void addMeaning(String meaning) {
        if (meaning != null && !meaning.trim().isEmpty()) {
            meanings.add(meaning.trim());
        }
    }

    // Get all meanings as formatted string
    public String getMeaningsAsString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < meanings.size(); i++) {
            sb.append(i + 1).append(". ").append(meanings.get(i)).append("\n");
        }
        return sb.toString();
    }



    // Getter for etymology
    public String getEtymology() {
        return etymology;
    }

    // Setter for etymology
    public void setEtymology(String etymology) {
        this.etymology = etymology;
    }

    // Getter for example
    public String getExample() {
        return example;
    }

    // Setter for example
    public void setExample(String example) {
        this.example = example;
    }

    // Increment frequency
    public void incrementFrequency() {
        this.frequency++;
    }

    // Get frequency
    public int getFrequency() {
        return frequency;
    }

    @Override
    public String toString() {
        return "Word{" +
                "term='" + term + '\'' +
                ", meanings=" + meanings.size() +
                ", frequency=" + frequency +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Word)) return false;
        Word word = (Word) o;
        return Objects.equals(term, word.term);
    }

    @Override
    public int hashCode() {
        return Objects.hash(term);
    }

    @Override
    public int compareTo(Word other) {
        return this.term.compareTo(other.term);
    }
}
