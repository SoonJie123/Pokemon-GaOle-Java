package core;

import java.util.ArrayList;
import java.util.HashMap;

public class Player {
    private PlayerProfile playerProfile;
    private HashMap<String, Medal> medals;
    private Score score; // current battle score
    private ArrayList<Pokemon> chosenPokemon = new ArrayList<>();

    // Constructor
    public Player(PlayerProfile playerProfile, HashMap<String, Medal> medals) {
        if (playerProfile == null) {
            throw new IllegalArgumentException("PlayerProfile cannot be null.");
        }
        if (medals == null) {
            throw new IllegalArgumentException("Medals cannot be null.");
        }
        this.playerProfile = playerProfile;
        this.medals = medals;
        this.score = new Score();
    }

    // getters
    public PlayerProfile getPlayerProfile() {
        return playerProfile;
    }

    public HashMap<String, Medal> getMedals() {
        return medals;
    }

    public Score getScore() { 
        return score;
    }
    
    // pokemon that player chose to use in battle
    public void addChosenPokemon(Pokemon pokemon){
    	chosenPokemon.add(pokemon);
    }
    
    // reset for extra battle
    public void resetChosenPokemon() {
    	chosenPokemon.clear();
    }

    public ArrayList<Pokemon> getChosenPokemons() {
    	return chosenPokemon;
    }
    
    // check if at least one pokemon has hp above 0
    public boolean isPlayerAlive() {
        boolean pokemon1Fainted = chosenPokemon.get(0).getHp() >0;
        boolean pokemon2Fainted = chosenPokemon.get(1).getHp() >0;
        return pokemon1Fainted || pokemon2Fainted;
    }

    public void displayMedals() {
        System.out.println("\n=== Medal Collection ===");
        if (medals.isEmpty()) {
            System.out.println("You have not earned any medals yet.");
        } else {
            for (Medal medal : medals.values()) {
                medal.displayMedal();
            }
        }
    }

    public void addMedal(String medalType) {
        if (medalType == null || medalType.isEmpty()) {
            throw new IllegalArgumentException("Medal type cannot be null or empty.");
        }
        medals.computeIfAbsent(medalType, Medal::new).incrementCount();
    }

    
}

