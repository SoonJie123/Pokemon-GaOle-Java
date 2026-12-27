package core;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PlayerProfile implements Serializable {
    private static final long serialVersionUID = 1L;
    private String playerName;
    private int totalPokemonCaught;
    private List<Pokemon> playerCollection;
    private HashMap<String, Medal> medals;
    private Score totalScore;
    transient HighScore highScore = new HighScore();;

    // constructor
    public PlayerProfile(String playerName) {
        this.playerName = playerName;
        this.totalPokemonCaught = 0;
        this.playerCollection = new ArrayList<>();
        this.medals = new HashMap<>();
        this.totalScore = new Score(); 
    }

    // getters and setters
    public String getPlayerName() {
        return playerName;
    }

    public Score getTotalScore() {
        return totalScore; 
    }

    public void increaseTotalScore(int s) {
         totalScore.setScore(totalScore.getScoreInt()+s);
    }
    
    public void setHighScore() {
    	
    }

    public int getTotalPokemonCaught() {
        return totalPokemonCaught;
    }
    
    public void incrementPokemonCaught() {
        totalPokemonCaught = playerCollection.size();
    }

    public List<Pokemon> getPlayerCollection() {
        return new ArrayList<>(playerCollection);
    }
    
    public void deleteFromCollection(Pokemon p) {
    	for (Pokemon i : playerCollection) {
    		if (i == p) {
    			playerCollection.remove(p);
    			//System.out.println(p + " p is removed");
    			break;
    		}
    	}
    	
    }

    public void addPokemon(Pokemon pokemon) {
        //playerCollection.contains(pokemon);
        playerCollection.add(pokemon);
        incrementPokemonCaught();
    }

    public HashMap<String, Medal> getMedals() {
        return medals;
    }

    public void displayMedals() {
        if (medals.isEmpty()) {
            System.out.println("No medals earned yet.");
        } else {
            System.out.println("=== Your Medals ===");
            for (Medal medal : medals.values()) {
                medal.displayMedal();
            }
        }
    }

    // prints profile, pokemon collection, and top 5 scores
    public void displayProfile() {
        System.out.println("\n=== Player Profile ===");
        System.out.println("Player: " + playerName);
        System.out.println("Total Pokémon Caught: " + totalPokemonCaught);
        System.out.println("Total Score: " + getTotalScore().getScoreInt()); 
        System.out.println("High Score: " + highScore.getHighScoreIntByPlayerName(getPlayerName())); 
        System.out.println("\n=== Pokémon Collection ===");
        if (playerCollection.isEmpty()) {
            System.out.println("No Pokémon in your collection yet.");
        } else {
            for (Pokemon pokemon : playerCollection) {
                pokemon.displayInfo();
            }
        }
        if (highScore != null) {
            highScore.displayTopScores(5); // Specify the number of top scores to display
        }
    }

    public boolean saveProfile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(playerName + ".dat"))) {
            out.writeObject(this);
            System.out.println("Player profile saved successfully!");
            return true;
        } catch (IOException e) {
            System.out.println("Error saving player profile: " + e.getMessage());
            return false;
        }
    }

    public static PlayerProfile loadProfile(String playerName) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(playerName + ".dat"))) {
            PlayerProfile profile = (PlayerProfile) in.readObject();
            profile.highScore = new HighScore(); // Reinitialize transient highScore
            System.out.println("Player profile for " + playerName + " loaded successfully!");
            return profile;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading player profile: " + e.getMessage());
            return null;
        }
    }
}
