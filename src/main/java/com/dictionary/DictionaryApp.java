package com.dictionary;

import com.dictionary.models.Word;
import com.dictionary.service.DictionaryManager;
import com.dictionary.util.DataInitializer;
import java.util.*;

public class DictionaryApp {
    private static final DictionaryManager dictionaryManager = DictionaryManager.getInstance();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize dictionary with 100 words
        DataInitializer.initializeDictionary();

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getUserChoice();
            running = handleMenuChoice(choice);
        }

        System.out.println("\nThank you for using Dictionary Application!");
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           DICTIONARY APPLICATION - MAIN MENU           ");
        System.out.println("=".repeat(60));
        System.out.println("1.  Search Word");
        System.out.println("2.  Add New Word");
        System.out.println("3.  Display All Words (Sorted A-Z)");
        System.out.println("4.  Search Words Containing Text");
        System.out.println("5.  Update Word");
        System.out.println("6.  Delete Word");
        System.out.println("7.  Show Search History");
        System.out.println("8.  Clear Dictionary");
        System.out.println("0.  Exit");
        System.out.println("=".repeat(60));
        System.out.print("Enter your choice (0-8): ");
    }

    private static int getUserChoice() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }

    private static boolean handleMenuChoice(int choice) {
        scanner.nextLine(); // Consume newline
        switch (choice) {
            case 1:
                searchWord();
                break;
            case 2:
                addNewWord();
                break;
            case 3:
                displayAllWordsSorted();
                break;
            case 4:
                searchWordsContaining();
                break;
            case 5:
                updateWord();
                break;
            case 6:
                deleteWord();
                break;
            case 7:
                showSearchHistory();
                break;
            case 8:
                clearDictionary();
                break;
            case 0:
                return false;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
        return true;
    }

    private static void searchWord() {
        System.out.println("\n--- SEARCH WORD ---");
        System.out.print("Enter word to search: ");
        String term = scanner.nextLine().trim();

        if (term.isEmpty()) {
            System.out.println("Please enter a valid word.");
            return;
        }

        Word word = dictionaryManager.searchWord(term);
        if (word != null) {
            displayWordDetails(word);
        } else {
            System.out.println("Word not found in dictionary.");
        }
    }

    private static void addNewWord() {
        System.out.println("\n--- ADD NEW WORD ---");
        System.out.print("Enter word: ");
        String term = scanner.nextLine().trim();

        if (term.isEmpty()) {
            System.out.println("Please enter a valid word.");
            return;
        }

        System.out.print("Enter etymology (origin of the word): ");
        String etymology = scanner.nextLine().trim();

        System.out.print("Enter example usage: ");
        String example = scanner.nextLine().trim();

        Word word = new Word(term, etymology, example);

        System.out.print("How many meanings do you want to add? ");
        int meaningCount = 0;
        try {
            meaningCount = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("Invalid input!");
            return;
        }

        for (int i = 1; i <= meaningCount; i++) {
            System.out.print("Enter meaning " + i + ": ");
            String meaning = scanner.nextLine().trim();
            if (!meaning.isEmpty()) {
                word.addMeaning(meaning);
            }
        }

        dictionaryManager.addWord(word);
        System.out.println("Word added successfully!");
    }

    private static void displayAllWordsSorted() {
        System.out.println("\n--- ALL WORDS (SORTED A-Z) ---");
        List<Word> words = dictionaryManager.getWordsSorted();

        if (words.isEmpty()) {
            System.out.println("No words in dictionary.");
            return;
        }

        for (int i = 0; i < words.size(); i++) {
            Word w = words.get(i);
            System.out.printf("%3d. %-20s | Meanings: %d | Frequency: %d\n",
                    i + 1, w.getTerm(), w.getMeanings().size(),
                    w.getFrequency());
        }
    }

    private static void searchWordsContaining() {
        System.out.println("\n--- SEARCH WORDS CONTAINING TEXT ---");
        System.out.print("Enter text to search in word names: ");
        String text = scanner.nextLine().trim();

        if (text.isEmpty()) {
            System.out.println("Please enter valid text.");
            return;
        }

        List<Word> results = dictionaryManager.searchWordsContaining(text);

        if (results.isEmpty()) {
            System.out.println("No words found containing '" + text + "'.");
        } else {
            System.out.println("Found " + results.size() + " word(s) containing '" + text + "':\n");
            for (int i = 0; i < results.size(); i++) {
                System.out.println((i + 1) + ". " + results.get(i).getTerm());
            }
        }
    }

    private static void updateWord() {
        System.out.println("\n--- UPDATE WORD ---");
        System.out.print("Enter word to update: ");
        String term = scanner.nextLine().trim();

        Word existingWord = dictionaryManager.searchWord(term);
        if (existingWord == null) {
            System.out.println("Word not found.");
            return;
        }

        System.out.println("Current word details:");
        displayWordDetails(existingWord);

        System.out.print("Add new meaning (or press Enter to skip): ");
        String newMeaning = scanner.nextLine().trim();
        if (!newMeaning.isEmpty()) {
            existingWord.addMeaning(newMeaning);
        }

        dictionaryManager.updateWord(term, existingWord);
        System.out.println("Word updated successfully!");
    }

    private static void deleteWord() {
        System.out.println("\n--- DELETE WORD ---");
        System.out.print("Enter word to delete: ");
        String term = scanner.nextLine().trim();

        if (dictionaryManager.deleteWord(term)) {
            System.out.println("Word deleted successfully!");
        } else {
            System.out.println("Word not found.");
        }
    }

    private static void showSearchHistory() {
        System.out.println("\n--- SEARCH HISTORY ---");
        List<String> mostSearched = dictionaryManager.getMostSearchedWords(10);

        if (mostSearched.isEmpty()) {
            System.out.println("No search history available.");
            return;
        }

        Map<String, Integer> history = dictionaryManager.getSearchHistory();
        System.out.println("Top 10 most searched words:\n");
        for (int i = 0; i < mostSearched.size(); i++) {
            String word = mostSearched.get(i);
            int count = history.get(word);
            System.out.printf("%2d. %-20s - Searched %d time(s)\n", i + 1, word, count);
        }
    }

    private static void clearDictionary() {
        System.out.println("\n--- CLEAR DICTIONARY ---");
        System.out.print("Are you sure? This will delete all words. (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (confirmation.equals("yes")) {
            dictionaryManager.clearDictionary();
            System.out.println("Dictionary cleared!");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    private static void displayWordDetails(Word word) {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("WORD: " + word.getTerm().toUpperCase());
        System.out.println("-".repeat(60));
        if (word.getEtymology() != null) {
            System.out.println("Etymology: " + word.getEtymology());
        }
        if (word.getExample() != null) {
            System.out.println("Example: " + word.getExample());
        }
        System.out.println("\nMeanings:");
        System.out.print(word.getMeaningsAsString());
        System.out.println("Search Frequency: " + word.getFrequency());
        System.out.println("-".repeat(60));
    }
}
