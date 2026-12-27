package mechanics;

import core.Enemy;
import core.Player;
import core.PlayerProfile;
import core.Pokemon;
import core.PokemonDatabase;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class ExtraBattle {
    private static final int EXTRA_BATTLE_CHANCE = 100; // 100% chance for extra battle
    private Random random;
    private static Scanner scanner = new Scanner (System.in);

    // Constructor
    public ExtraBattle() {
        this.random = new Random();
    }

    public boolean triggerExtraBattle() {
        int chance = random.nextInt(100);
        return chance < EXTRA_BATTLE_CHANCE;
    }

    public void startExtraBattle(Player player, Enemy enemy) {
        System.out.println("\n=== Extra Battle Triggered! ===");
        
        // check if player has at least 2 alive pokemon
        List<Pokemon> playerPokemons = player.getPlayerProfile().getPlayerCollection();
    	int count = 0;
    	
    	for (Pokemon p : playerPokemons) {
    		if (p.getHp() <= 0) {
    			count++;
    		}
    	}
    	if (count >= playerPokemons.size()-1) {
    		System.out.println("Your Pokémon are unable to battle");
    		return;
    	}
        
        // Display enemy Pokémon
        System.out.println("Enemy Pokémon:");
        enemy.getPokemon1().displayInfo();
        //display art
        enemy.getPokemon2().displayInfo();
        

        // Player selects their Pokémon
        //player chooses 2 pokemon to bring to battle
        Pokemon playerPokemon1;
        Pokemon playerPokemon2;
        PlayerProfile playerProfile = player.getPlayerProfile();
        player.resetChosenPokemon();
        
        //rent 2
        if (playerProfile.getTotalPokemonCaught() == 0) {
        	System.out.println("\nYou dont have enough Pokémon. Choose from rental Pokémon:");
            playerPokemon1 = chooseRentalPokemon();
            player.addChosenPokemon(playerPokemon1);

            playerPokemon2 = chooseRentalPokemon(); 
            player.addChosenPokemon(playerPokemon2);

        //rent 1
        } else if (playerProfile.getTotalPokemonCaught() == 1) {
            playerPokemon1 = choosePokemonForBattle(playerProfile);
            player.addChosenPokemon(playerPokemon1);
            System.out.println("\nYou dont have enough Pokémon. Choose from rental Pokémon:");
            playerPokemon2 = chooseRentalPokemon();
            player.addChosenPokemon(playerPokemon2);
            
        //pick normally
        } else if (playerProfile.getTotalPokemonCaught() >= 2) {
        	playerPokemon1 = choosePokemonForBattle(playerProfile);
        	player.addChosenPokemon(playerPokemon1);

        	boolean notValid = true;
        	do {
        		playerPokemon2 = choosePokemonForBattle(playerProfile);
        		
        		if (playerPokemon2 == playerPokemon1) {
        			System.out.println("\nYou already chose this Pokémon. Please select again.");
        			notValid = true;
        		} else if (playerPokemon2.getDiskNumber().equals(playerPokemon1.getDiskNumber())) {
        			System.out.println("\nUnable to play two of the same Pokémon discs. Please select again.");
        			notValid = true;
        		} else {
        			notValid = false;
        		}
        	} while (notValid);
        	player.addChosenPokemon(playerPokemon2);
        }
        // Start the extra battle using the Battle class
        Battle extraBattle = new Battle(
                player,
                enemy,
                player.getPlayerProfile(),
                player.getMedals()
        );

        extraBattle.startBattle();

        // Add bonus points for completing the extra battle
        System.out.println("");
        player.getScore().increaseScore(100); // Bonus score for completing the extra battle
        System.out.println("You earned 100 bonus points for completing the extra battle!");
    }
    
    private static Pokemon choosePokemonForBattle(PlayerProfile playerProfile) {
    	List<Pokemon> playerPokemons = playerProfile.getPlayerCollection();
    	
        System.out.println("\n=== Choose Your Pokémon ===");
        
        for (int i = 0; i < playerPokemons.size(); i++) {
            System.out.print((i + 1) + ". ");
            playerPokemons.get(i).displayInfo();
        }

        int choice = -1;
        while (true) {
            try {
                System.out.print("\nEnter the number of the Pokémon you want to use: ");
                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= 1 && choice <= playerPokemons.size()) {
                    if (playerPokemons.get(choice - 1).getHp() > 0) {
                        break;
                    } else {
                        System.out.println(playerPokemons.get(choice - 1).getName() + " has fainted. Please select another Pokémon.");
                    }
                } else {
                    System.out.println("\nInvalid choice. Please select a number between 1 and " + playerPokemons.size() + ".");
                }
            } catch (InputMismatchException e) { 
                System.out.println("\nInvalid input! Please enter a valid number between 1 and " + playerPokemons.size() + ".");
                scanner.nextLine(); 
            }
        }
        return playerPokemons.get(choice - 1);
    }

    
    private static Pokemon chooseRentalPokemon() {
       	VisualEnhancer visualEnhancer = new VisualEnhancer();
           Pokemon rental1 = PokemonDatabase.createPokemonByName("bulbasaur");
           Pokemon rental2 = PokemonDatabase.createPokemonByName("charmander");
           Pokemon rental3 = PokemonDatabase.createPokemonByName("squirtle");
           System.out.println("\n=== Rental Pokémon ===");
           System.out.print("1. ");
           rental1.displayInfo();
           System.out.print(visualEnhancer.getPokemonArt("bulbasaur"));
          
           System.out.print("2. ");
           rental2.displayInfo();
           System.out.print(visualEnhancer.getPokemonArt("charmander"));
          
           System.out.print("3. ");
           rental3.displayInfo();
           System.out.print(visualEnhancer.getPokemonArt("squirtle"));

           System.out.print("\nEnter the number of the rental Pokémon you want to use: ");
           int choice = 0;
           boolean validInput = false;
           while (!validInput) {
               try {
                   choice = scanner.nextInt();
                   scanner.nextLine();
                   if (choice >= 1 && choice <= 3) {
                       validInput = true;
                   } else {
                       System.out.println("Invalid choice. Please select a number between 1 and 3.");
                   }
               } catch (InputMismatchException e) {
                   System.out.println("Invalid input. Please enter a number.");
                   scanner.nextLine();
               }
           }
           return (choice == 1) ? rental1 : (choice == 2) ? rental2 : rental3;
       }

}