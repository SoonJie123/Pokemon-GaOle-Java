package core;

import java.io.*;
import java.util.*;

public class HighScore {
    private final String highScoreFile = "highscores.dat";
    private final Map<String, Integer> highScores;

    // Constructor to load existing high scores
    public HighScore() {
        highScores = new HashMap<>();
        loadHighScores();
    }

    /**
     * Updates the high scores with a new player's score.
     * If the player already exists, the score is updated only if it is higher than the current high score.
     */
    public void updateHighScores(String playerName, int score) {
        if (highScores.containsKey(playerName)) {
            if (score > highScores.get(playerName)) {
                highScores.put(playerName, score);
                System.out.println(playerName + "'s high score updated to: " + score);
            }
        } else {
            highScores.put(playerName, score);
            //System.out.println(playerName + "'s high score added: " + score);
        }
        saveHighScores();
    }

    public void displayTopScores(int topN) {
        System.out.println("\n=== Top " + topN + " High Scores ===");
        if (highScores.isEmpty()) {
            System.out.println("No high scores yet.");
            return;
        }

        highScores.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue())) // Sort by score descending
                .limit(topN) // Limit to top N scores
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }

    public Integer getHighScoreIntByPlayerName(String playerName){
    	loadHighScores();
    	Map<String, Integer> scores = getAllHighScores();
    	
        if (scores.containsKey(playerName)) {
            return scores.get(playerName);
        }
        return 404;
    }
    
    /**
     * Saves the high scores to a file.
     */
    private void saveHighScores() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(highScoreFile))) {
            out.writeObject(highScores);
            System.out.println("High scores saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving high scores: " + e.getMessage());
        }
    }

    /**
     * Loads the high scores from a file.
     */
    @SuppressWarnings("unchecked")
    private void loadHighScores() {
        File file = new File(highScoreFile);
        if (!file.exists()) return;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(highScoreFile))) {
            Map<String, Integer> loadedScores = (Map<String, Integer>) in.readObject();
            highScores.putAll(loadedScores);
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading high scores: " + e.getMessage());
        }
    }

    /**
     * Retrieves all the high scores as a copy of the internal map.
     *
     * @return A copy of the high scores map.
     */
    public Map<String, Integer> getAllHighScores() {
        return new HashMap<>(highScores);
    }
}
