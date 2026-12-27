import java.io.File;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import core.*;
import mechanics.Battle;
import mechanics.ExtraBattle;
import mechanics.VisualEnhancer;

public class Main {
	static Scanner scanner = new Scanner(System.in);
	private static int courseSelected;
	private static VisualEnhancer visualEnhancer = new VisualEnhancer();
	
	private static void sleep(int mili) {
		try {
            Thread.sleep(mili); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
	}
	
	public static int menu() {
        int choice = 0;

        while (choice < 1 || choice > 3) {
            System.out.println("1. New Player");
            System.out.println("2. Load Player");
            System.out.println("3. View High Scores");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                if (choice < 1 || choice > 3) {
                    System.out.println("\nPlease enter a number between 1 and 3.");
                }
            }catch (InputMismatchException e) {
                System.out.println("\nPlease enter a number between 1 and 3.");
                scanner.nextLine();
            }
        }
        return choice;
    }

	
    public static void main(String[] args) {
    	
        HighScore highScoreManager = new HighScore();
        PlayerProfile playerProfile;
        
        Pokemon startPokemon, playerPokemon1, playerPokemon2, wildPokemon1, wildPokemon2, wildExtraPokemon1, wildExtraPokemon2;
        PokeBall pokeball;
        
        Enemy enemy, extraEnemy;
        Battle battle;
        ExtraBattle extraBattle;
        
        int choice = 0; // menu choice

        // Start Game Prompt
        System.out.println("=== Welcome to Pokémon Ga-Olé ===");
        System.out.println("Press Enter to Start the Game...");
        scanner.nextLine(); // Wait for user to press Enter

        // Proceed to New Player or Load Player
        choice = menu();
        scanner.nextLine(); 
        if (choice == 1) {
            System.out.print("Enter your player name: ");
            String playerName = scanner.nextLine();

            File profileFile = new File(playerName + ".dat");
            if (profileFile.exists()) {
                System.out.println("A player profile with this name already exists. Please choose a different name or load the existing profile.");
                return;
            }

            playerProfile = new PlayerProfile(playerName);
            System.out.println("New player profile created for: " + playerName);

        } else if (choice == 2) {
            System.out.print("Enter the name of the profile to load: ");
            String playerName = scanner.nextLine();
            playerProfile = PlayerProfile.loadProfile(playerName);

            if (playerProfile == null) {
                System.out.println("Failed to load player profile. Exiting...");
                return;
            }

            healPlayerPokemons(playerProfile);

            System.out.println("\n=== Your Pokémon Collection ===");
            if (playerProfile.getPlayerCollection().isEmpty()) {
                System.out.println("No Pokémon captured yet.");
            } else {
                for (Pokemon pokemon : playerProfile.getPlayerCollection()) {
                    pokemon.displayInfo();
                }
            }

        } else if (choice == 3) {
            highScoreManager.displayTopScores(5); // Display top 5 high scores
            return;
        } else {
            System.out.println("Invalid choice.");
            return;
        }
		
        Player player = new Player(playerProfile, playerProfile.getMedals());
       
        //select a course
    	System.out.println("\nSelect a course!:");
    	System.out.print("Enter the number of the course you want to select: ");
    	courseSelected = courseSelection();
    	
        //3 pokemon to catch
        startPokemon = chooseStarterPokemon();
        
        pokeball = new PokeBall("Pokéball", 1);
        
		visualEnhancer.displayCaptureAnimation(pokeball, startPokemon);
		visualEnhancer.displayCaptureSuccess(startPokemon);
		
		System.out.println("\nDo you want to keep the pokemon? (yes/no)");
        String keepChoice = scanner.nextLine();
        if (keepChoice.equalsIgnoreCase("yes") || keepChoice.equalsIgnoreCase("y")) {
        	playerProfile.addPokemon(startPokemon);
        }else {
        	System.out.println(startPokemon.getName() + " is released back into the wild~");
        }
		
        //wild pokemon appear
        wildPokemon1 = Course.getCourseByNumber(courseSelected).spawnRandomPokemon();
        wildPokemon2 = Course.getCourseByNumber(courseSelected).spawnRandomPokemon();

        System.out.println("\nTwo wild Pokémon have appeared!");
        System.out.print("1. ");
        wildPokemon1.displayInfo();
        System.out.print("2. ");
        wildPokemon2.displayInfo();
        
        //player chooses 2 pokemon to bring to battle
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
            
        //pick normally - check if player pick duplicate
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

        //battle time
        enemy = new Enemy(wildPokemon1, wildPokemon2);
        battle = new Battle(player, enemy, playerProfile, player.getMedals());
        battle.startBattle();

        //extra battle time
        extraBattle = new ExtraBattle();
        if (extraBattle.triggerExtraBattle()) {
        	wildExtraPokemon1 = Course.getCourseByNumber(courseSelected).spawnRandomPokemon();
            wildExtraPokemon2 = Course.getCourseByNumber(courseSelected).spawnRandomPokemon();
            extraEnemy = new Enemy(wildExtraPokemon1,  wildExtraPokemon2);
            extraBattle.startExtraBattle(player, extraEnemy);
        } else {
            System.out.println("\nNo Extra Battle triggered.");
        }

        //final summary
        sleep(1000);
        System.out.println("\n=== Final Summary ===");
        
        // Update high scores
        highScoreManager.updateHighScores(playerProfile.getPlayerName(), player.getScore().getScoreInt());
        playerProfile.increaseTotalScore(player.getScore().getScoreInt());

        if (playerProfile.saveProfile()) {
            //System.out.println("Player profile saved successfully!");
        } else {
            System.out.println("Failed to save player profile.");
        }
        
        playerProfile.displayProfile();
        player.displayMedals();
        
        System.out.println("\nfin.");
        
        scanner.close();
    }

    private static void healPlayerPokemons(PlayerProfile playerProfile) {
        System.out.println("\nHealing all your Pokémon...");
        for (Pokemon pokemon : playerProfile.getPlayerCollection()) {
            pokemon.setHp(pokemon.getMaxHp());
        }
        sleep(200);
        System.out.println("All Pokémon have been fully healed!");
        sleep(200);
    }
    
    private static int courseSelection() {
        int choice = -1;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.println("Select a course!: ");
                System.out.println("1. Alola Setting Off Course ");
                System.out.println("2. Blazing Fire Course");
                System.out.println("3. Water Types One After Another Course");
                System.out.println("4. Mystery Course");
                System.out.println("5. Journey Partners Course");
                System.out.println("6. Pikachu Outbreak-chu!!");
                System.out.print("Enter the number of the course you want to select: ");
               
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline character
                if (choice < 1 || choice > 6) {
                    System.out.println("\nInvalid choice. Please select a number between 1 and 6.\n");
                } else {
                    validInput = true;
                }
            } catch (InputMismatchException e) { 
                System.out.println("\nInvalid input! Please enter a number between 1 and 6.\n");
                scanner.nextLine(); // Clear invalid input
            }
        }
        return choice;
    }

    private static Pokemon choosePokemonForBattle(PlayerProfile playerProfile) {
        System.out.println("\n=== Choose Your Pokémon ===");
        List<Pokemon> playerPokemons = playerProfile.getPlayerCollection();
        for (int i = 0; i < playerPokemons.size(); i++) {
            System.out.print((i + 1) + ". ");
            playerPokemons.get(i).displayInfo();
        }
        System.out.print("Enter the number of the Pokémon you want to use: ");
        int choice = -1;
        while (true) {
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline
                if (choice >= 1 && choice <= playerPokemons.size()) {
                    break;
                } else {
                    System.out.println("\nInvalid choice. Please select a valid Pokémon number.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid input! Please enter a valid Pokémon number.");
                scanner.nextLine(); // Clear invalid input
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
        
        int choice = -1;
        while (true) {
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline
                if (choice >= 1 && choice <= 3) {
                    break;
                } else {
                    System.out.println("\nInvalid choice. Please select a number between 1 and 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid input! Please enter a number between 1 and 3.");
                scanner.nextLine(); // Clear invalid input
            }
        }
        return (choice == 1) ? rental1 : (choice == 2) ? rental2 : rental3;
    }

    
    private static Pokemon chooseStarterPokemon() {
    	Pokemon p1, p2, p3;
    	int starterChoice;
    	
    	p1 = Course.getCourseByNumber(courseSelected).spawnRandomPokemon();
    	// reroll if p1 = p2
    	do {
    		p2 = Course.getCourseByNumber(courseSelected).spawnRandomPokemon();
    	} while (p2.getDiskNumber() == p1.getDiskNumber());
    	
    	// reroll if p3 = p1 or p3 = p2
    	do {
    		p3 = Course.getCourseByNumber(courseSelected).spawnRandomPokemon();
    	} while ((p3.getDiskNumber() == p1.getDiskNumber()) || p3.getDiskNumber() == p2.getDiskNumber());
    	
        System.out.println("\n3 Pokémon have appeared!");
        System.out.print("1. ");
        p1.displayInfo();
        System.out.print(visualEnhancer.getPokemonArt(p1.getName().toLowerCase()));
        
        System.out.print("2. ");
        p2.displayInfo();
        System.out.print(visualEnhancer.getPokemonArt(p2.getName().toLowerCase()));
        
        System.out.print("3. ");
        p3.displayInfo();
        System.out.print(visualEnhancer.getPokemonArt(p3.getName().toLowerCase()));

        System.out.print("\nEnter the number of the Pokémon you want to catch!: ");
        starterChoice = -1;
        while (true) {
            try {
                starterChoice = scanner.nextInt();
                scanner.nextLine(); // Clear newline
                if (starterChoice >= 1 && starterChoice <= 3) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please select a number between 1 and 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number between 1 and 3.");
                scanner.nextLine(); // Clear invalid input
            }
        }
        return (starterChoice == 1) ? p1 : (starterChoice == 2) ? p2 : p3;
    }

    
}
