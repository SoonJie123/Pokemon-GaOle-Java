package mechanics;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import core.Course;
import core.Enemy;
import core.Medal;
import core.Player;
import core.PlayerProfile;
import core.PokeBall;
import core.Pokemon;
import core.Score;
import java.io.IOException;


public class Battle {
	private Scanner scanner = new Scanner (System.in);
	private Random random = new Random();
	private VisualEnhancer visualEnhancer;
	private PlayerProfile playerProfile;
	
    private Player player;
    private Pokemon playermon1;
    private boolean specialMoveUsed1;
    private int specialMoveRound1;
    
    private Pokemon playermon2;
    private boolean specialMoveUsed2;
    private int specialMoveRound2;
    Pokemon playerTargets; 
    
    private Enemy enemy;
    private Pokemon enemymon1;
    private Pokemon enemymon2;
    Pokemon enemyTargets;
    
    private HashMap<String, Medal> playerMedals;
    private HashMap<String, Integer> medalsEarnedInBattle;
    private List<PokeBall> pokeballs = PokeBall.initializePokeballs();
    
    private Score score;
    private int battleScore;
    private boolean playerWon = false;

    // Constructor
    public Battle(Player player, Enemy enemy, PlayerProfile playerProfile, HashMap<String, Medal> playerMedals) {
    	this.playerProfile = playerProfile;
        this.visualEnhancer = new VisualEnhancer();
    	
    	this.player = player;
        this.playermon1 = player.getChosenPokemons().get(0);
        this.specialMoveUsed1 = false;
        this.specialMoveRound1 = random.nextInt(3) + 2; // Randomize special move availability between rounds 2-4
        
        this.playermon2 = player.getChosenPokemons().get(1);
        this.specialMoveUsed2 = false;
        this.specialMoveRound2 = getSpecialMoveRound2();
        
        this.enemy = enemy;
        this.enemymon1 = enemy.getPokemon1();
        this.enemymon2 = enemy.getPokemon2();
        
        this.playerMedals = playerMedals;
        this.medalsEarnedInBattle = new HashMap<>();
        this.score = player.getScore(); // Initialize score
    }

    // Getter
    public Enemy getEnemy() {
        return this.enemy;
    }
    
    public Player getPlayer() {
    	return this.player;
    }
    
    private int getSpecialMoveRound2() {
    	do {
    		specialMoveRound2 = random.nextInt(3) + 2;
    	}while (specialMoveRound2 == specialMoveRound1);
    	return specialMoveRound2;
    }

    // Start the battle
    public void startBattle() {
        int round = 1;
        
        //target the opposing pokemon with the lowest hp 
        playerTargets = getPlayerTarget();
        enemyTargets = getEnemyTarget();
        
        // start battle
        System.out.println("=== Battle Start! ===");
        
        // display initial HP values
        System.out.println("\nInitial HP:");
        System.out.println(playermon1.getName() + " (Player): " + playermon1.getHp());
        System.out.println(playermon2.getName() + " (Player): " + playermon2.getHp());
        System.out.println(enemymon1.getName() + " (Enemy): " + enemymon1.getHp());
        System.out.println(enemymon2.getName() + " (Enemy): " + enemymon2.getHp());

        // while both alive, continue battle, if one dead (both isn't alive) stop battle
        while (player.isPlayerAlive() && enemy.isEnemyAlive()) {
        	
        	// display art
            System.out.print("\n====== Player ====== ");
            visualEnhancer.displayPokemonArt(playermon1);
            visualEnhancer.displayPokemonArt(playermon2);
            sleep(100);
            System.out.print("\n====== Enemy ======");
            visualEnhancer.displayPokemonArt(enemymon1);
            visualEnhancer.displayPokemonArt(enemymon2);
            sleep(100);
        	
            System.out.println("\n--- Round " + round + " ---");
            System.out.println("Press Enter to start the round...");
            scanner.nextLine();

            // Player's turn
            System.out.print("== Your turn ==");
            playerMove(specialMoveRound1, specialMoveUsed1, playermon1, round);
            playerMove(specialMoveRound2, specialMoveUsed2, playermon2, round);
            
            // Enemy's turn
            System.out.print("\n== Enemy's turn ==");
            enemyAttack(enemymon1, enemyTargets);
            enemyAttack(enemymon2, enemyTargets);

            round++;

            // Debugging: Display HP values after each round
            System.out.println("\n== HP after round " + round + " ==");
            System.out.println(playermon1.getName() + " (Player): " + playermon1.getHp());
            System.out.println(playermon2.getName() + " (Player): " + playermon2.getHp());
            System.out.println(enemymon1.getName() + " (Enemy): " + enemymon1.getHp());
            System.out.println(enemymon2.getName() + " (Enemy): " + enemymon2.getHp());
        }
        
        if (player.isPlayerAlive()) { // player won
        	playerWon = true;
        	
        	System.out.println("\n== Catch Time ! ==");
        	System.out.print("1. ");
        	enemymon1.displayInfo();
        	System.out.println(visualEnhancer.getFaintedPokemonArt(enemymon1.getName()));
        	System.out.print("2. ");
        	enemymon2.displayInfo();
        	System.out.println(visualEnhancer.getFaintedPokemonArt(enemymon2.getName()));
        	
           	System.out.println("Would you like to catch the Pokémon? (yes/no)");
           	String catchChoice = scanner.nextLine();
           	
           	if (catchChoice.equalsIgnoreCase("yes") || catchChoice.equalsIgnoreCase("y")) {
           	    System.out.println("Enter the number of the Pokémon you would like to catch: ");
           	    int choice = -1;
           	    while (true) {
           	        try {
           	            choice = scanner.nextInt();
           	            scanner.nextLine(); // Clear newline
           	            if (choice >= 1 && choice <= 2) {
           	                break;
           	            } else {
           	                System.out.println("Invalid choice. Please select again.");
           	                System.out.println("Enter the number of the Pokémon you would like to catch: ");
           	            }
           	        } catch (InputMismatchException e) { 
           	            System.out.println("Invalid input! Please enter a valid number (1 or 2).");
           	            scanner.nextLine(); // Clear invalid input
           	        }
           	    }
           	    
           	    if (choice == 1) {
           	        attemptCatch(enemymon1);
           	    } else if (choice == 2) {
           	        attemptCatch(enemymon2);
           	    }
           	    
           	    System.out.println("\nWould you like to catch the remaining Pokémon? (yes/no)");
           	    String secondCatchChoice = scanner.nextLine();
           	    if (secondCatchChoice.equalsIgnoreCase("yes") || secondCatchChoice.equalsIgnoreCase("y")) {
           	        choice = (choice == 1) ? 2 : 1; // If choice is 1, set to 2; otherwise, set to 1
           	        if (choice == 1) {
           	            attemptCatch(enemymon1);
           	        } else if (choice == 2) {
           	            attemptCatch(enemymon2);
           	        }
       	    	}
           	}
	            
	            // trade chance
	            // player caught both pokes
	            if (playerProfile.getPlayerCollection().contains(enemymon1) && playerProfile.getPlayerCollection().contains(enemymon2)) { 
	        		// find higher grade
	            	if (enemymon1.getGrade() >= enemymon2.getGrade()) {
	            		playerProfile.deleteFromCollection(enemymon1);
	        			enemymon1 = tradeChance(random.nextDouble(), enemymon1);
	        			playerProfile.addPokemon(enemymon1);
	        			
	        		} else if (enemymon1.getGrade() < enemymon2.getGrade()) {
	        			playerProfile.deleteFromCollection(enemymon2);
	        			enemymon2 = tradeChance(random.nextDouble(), enemymon2);
	        			playerProfile.addPokemon(enemymon2);
	        		}
	            	
	            // caught 1st
	        	} else if (playerProfile.getPlayerCollection().contains(enemymon1)) {
	        		playerProfile.deleteFromCollection(enemymon1);
        			enemymon1 = tradeChance(random.nextDouble(), enemymon1);
        			playerProfile.addPokemon(enemymon1);
	        		
	        	// caught 2nd
	        	} else if (playerProfile.getPlayerCollection().contains(enemymon2)) {
	        		playerProfile.deleteFromCollection(enemymon2);
        			enemymon2 = tradeChance(random.nextDouble(), enemymon2);
        			playerProfile.addPokemon(enemymon2);
	        	}
	        	
        }
        
        sleep(1000);
        System.out.println("\n=== Battle Over ===");
        
        if (playerWon) {
        	System.out.println("\n==== You Won! ====");
            awardMedals();
            battleScore += 5000; // Points earned for battle
        } else {

        	System.out.println("\n=== You Lost! ===");
        	battleScore = (int) (battleScore * 0.25); // get some score
        	
        }
        System.out.println("\n=== Score ===");
        score.increaseScore(battleScore); // Update score
        System.out.println("Score earned in this battle: " + battleScore);

        displayMedalsEarnedInBattle();
    }
    
    // choose a target for enemy pokémon to attack
    private Pokemon getEnemyTarget() {
    	if (playermon1.getHp() <= 0) { //1st dead
    		return playermon2;
    		
    	} else if (playermon2.getHp() <= 0) { //2nd dead
    		return playermon1;
    		
    	} else if (playermon1.getHp() <= playermon2.getHp()) { //1st has less hp or equal hp to 2nd
    		return playermon1;
    		
    	} else { 
    		return playermon2;
    	}
    }
    
    // choose a target for player pokemons to attack
    private Pokemon getPlayerTarget() {
    	if (enemymon1.getHp() <= 0) { 
    		return enemymon2;
    		
    	} else if (enemymon2.getHp() <= 0) {
    		return enemymon1;
    		
    	} else if (enemymon1.getHp() <= enemymon2.getHp()) { 
    		return enemymon1;
    		
    	} else { 
    		return enemymon2;
    	}
    }

    private void playerMove(int specialRound, boolean specialUsed, Pokemon playermon, int round) {
    	
    	// if its a special move round
    	if (round >= specialRound && !specialUsed && playermon.getSpecialMove() != null) {
        	// use the special move
            useSpecialAbility(playermon, playerTargets);
                
        } else { // its not a special move round
        	playerAttack(playermon, playerTargets);
        }
    }
    
    // player pokemon attack - player has attack roulette
    private void playerAttack(Pokemon attacker, Pokemon defender) {
    	String rouletteResult;
    	double rouletteBonus;
    	double effectiveness = attacker.getType().getEffectiveness(attacker, defender, false);
    	int baseDamage, damage;
    	boolean isCritical = random.nextInt(100) <= 10;
    	
        if (attacker.getHp() <= 0) { // dead pokemon don't get to play
        	System.out.println("\n"+ attacker.getName() + " is unable to battle because it fainted!");
        	System.out.println(visualEnhancer.getFaintedPokemonArt(attacker.getName()));
        } else if (defender.getHp() <= 0) {
        	System.out.println("");
	    	System.out.println(visualEnhancer.getFaintedPokemonArt(defender.getName()));
        } else { // attacker is alive
        	visualEnhancer.displayBattleAnimationStart(attacker, defender, attacker.getMove().getName());
        	sleep(200);
        	System.out.println("\n==Attack Roulette!==");
            System.out.print("Press Enter to stop the randomizer!");
            sleep(500);
            System.out.print("!");
            sleep(500);
            System.out.print("!");
            sleep(200);
            
        	rouletteResult = attackRoulette();
        	rouletteBonus = 1.0;
        	
        	switch (rouletteResult) {
        	case "10":
        		rouletteBonus = 1.10;
        		System.out.println("\n" + attacker.getName() + "'s attack increased by 10%!");
        		break;
        	case "20":
        		rouletteBonus = 1.20;
        		System.out.println("\n" + attacker.getName() + "'s attack increased by 20%!");
        		break;
        	case "50":
        		rouletteBonus = 1.50;
        		System.out.println("\n" + attacker.getName() + "'s attack increased by 50%!");
        		break;
        	}

	        baseDamage = (int) (((attacker.getAtk() * rouletteBonus) * effectiveness  - defender.getDef() * 0.3));
	        damage = Math.max(10, Math.min(baseDamage, defender.getHp()));
        	
	        visualEnhancer.displayBattleAnimationEnd(attacker, defender, attacker.getMove().getName());

	        if (isCritical) {
	            damage *= 1.5;
	            System.out.println("Critical hit!");
	            battleScore += 500;
	        }
	        
	        if (effectiveness == 0) {
	        	System.out.println(attacker.getName() + " had no effect on " + defender.getName());
	        } else if (effectiveness == 0.5) {
	        	System.out.println(defender.getName() + " takes damage!");
	        	System.out.println("It's not very effective...");
	        } else if (effectiveness == 2) {
	        	System.out.println(defender.getName() + " takes damage!");
	        	System.out.println("It's super effective!");
	        } else {
	        	System.out.println(defender.getName() + " takes damage!");
	        }
	        	
	        defender.receiveDamage(damage);
	        
	        // every time something gets attacked, it might die, and the targets need to be switched
	        playerTargets = getPlayerTarget(); 
	        
	        // add score by how much dmg was dealt
	        battleScore += (damage*100);
        }
    }
    
    // enemy attack - player has defense roulette
    private void enemyAttack(Pokemon attacker, Pokemon defender) {
    	String rouletteResult;
    	double rouletteBonus;
    	double effectiveness = attacker.getType().getEffectiveness(attacker, defender, false);
    	int baseDamage, damage;
    	boolean isCritical = random.nextInt(100) <= 10;
    	
        if (attacker.getHp() <= 0) { // dead pokemon don't get to play
        	System.out.println("\n"+ attacker.getName() + " is unable to battle because it fainted!");
        	System.out.println(visualEnhancer.getFaintedPokemonArt(attacker.getName()));
        } else if (defender.getHp() <= 0) {
        	System.out.println("");
	    	System.out.println(visualEnhancer.getFaintedPokemonArt(defender.getName()));
        } else { // attacker is alive
        	visualEnhancer.displayBattleAnimationStart(attacker, defender, attacker.getMove().getName());
        	
        	System.out.println("\n==Defense Roulette!==");
            System.out.print("Press Enter to stop the randomizer!");
            sleep(500);
            System.out.print("!");
            sleep(500);
            System.out.print("!");
            
        	rouletteResult = defenseRoulette();
        	rouletteBonus = 0;
        	
        	if (rouletteResult.equals("defense")) {
        		System.out.println("\n" + defender.getName() + "'s defense rose!");
        		rouletteBonus = 0.4;
        	}
        	
	        baseDamage = (int) ((attacker.getAtk() * effectiveness  - defender.getDef() * (0.3 + rouletteBonus)));
	        damage = Math.max(10, Math.min(baseDamage, defender.getHp()));
        	
	        visualEnhancer.displayBattleAnimationEnd(attacker, defender, attacker.getMove().getName());

	        if (isCritical) {
	            damage *= 1.5;
	            System.out.println("Critical hit!");
	        }
	        
	        if (rouletteResult.equals("evade")) {
	        	System.out.println("\n" + defender.getName() + " dodged " + attacker.getName() + "'s attack!");
	        	defender.receiveDamage(0);
	        
	        } else {
	        	if (effectiveness == 0) {
	        		System.out.println(attacker.getName() + " had no effect on " + defender.getName());
		        } else if (effectiveness == 0.5) {
		        	System.out.println(defender.getName() + " takes damage!");
		        	System.out.println("It's not very effective...");
		        } else if (effectiveness == 2) {
		        	System.out.println(defender.getName() + " takes damage!");
		        	System.out.println("It's super effective!");
		        } else {
		        	System.out.println(defender.getName() + " takes damage!");
		        }
	        	defender.receiveDamage(damage);
	        }
	        
	        // every time something gets attacked, it might die, and the targets need to be switched
	        playerTargets = getPlayerTarget(); 
	        enemyTargets = getEnemyTarget();
        }
    }

    // Use a special move
    private void useSpecialAbility(Pokemon attacker, Pokemon defender) {
    	double effectiveness = attacker.getType().getEffectiveness(attacker, defender, false);
		int specialDamage = (int) ((attacker.getAtk() * 2) * effectiveness);
	    specialDamage = Math.max(20, Math.min(specialDamage, defender.getHp()));
        boolean isCritical = random.nextInt(100) <= 10;
		
		if (attacker.getHp() <= 0) { // dead pokemon don't get to play
	    	System.out.println("\n" + attacker.getName() + " is unable to battle because it fainted!");
	    	System.out.println(visualEnhancer.getFaintedPokemonArt(attacker.getName()));
	    } else if (defender.getHp() <= 0) {
        	System.out.println("");
	    	System.out.println(visualEnhancer.getFaintedPokemonArt(defender.getName()));
        } else { // attacker is alive
	    	System.out.println("\n== Z-Move Chance! ==");
            System.out.print("Press Enter to stop the randomizer!");
            sleep(500);
            System.out.print("!");
            sleep(500);
            System.out.print("!");
	        
	        // roulette
	        if (specialAbilityChance() == false) { 
	        	// normal battle instead
	        	playerAttack(attacker, defender);
	        }else {
	        	//player hit the roulette
	        	visualEnhancer.displaySpecialMoveAnimation(attacker, defender);
	        	System.out.println(attacker.getName() + " used Z-Move: " + attacker.getSpecialMove().getName() + "!");
	        	
	        	if (isCritical) {
		            specialDamage *= 1.5;
		            System.out.println("Critical hit!");
		            battleScore += 500;
		        }
	        	if (effectiveness == 0) {
		        	System.out.println(attacker.getName() + " had no effect on " + defender.getName());
		        } else if (effectiveness == 0.5) {
		        	System.out.println(defender.getName() + " takes damage!");
		        	System.out.println("It's not very effective...");
		        } else if (effectiveness == 2) {
		        	System.out.println(defender.getName() + " takes damage!");
		        	System.out.println("It's super effective!");
		        } else {
		        	System.out.println(defender.getName() + " takes damage!");
		        }
	        
		        defender.receiveDamage(specialDamage);
		        
		        // every time something gets attacked, it might die, and the targets need to be switched
		        playerTargets = getPlayerTarget(); 
		        enemyTargets = getEnemyTarget();
		        
		        if (attacker == playermon1) {
		        	specialMoveUsed1 = true;
		        }else {
		        	specialMoveUsed2 = true;
		        }
		        
		        battleScore += (specialDamage*200);
	        }
        }
    }
    
    // basically a roulette that randomly spits out MISS or CHANCE
    private boolean specialAbilityChance() {
    	try {
	        String[] specialMoveChance = new String[]{"[----MISS----]","[->>Z-MOVE<<-]"};
	        
	        for (int i = 0; i < 10; i++) { // 20 chances
	        	
	        	//get a random 
	            String item = specialMoveChance[new Random().nextInt(specialMoveChance.length)];

                System.out.print("\r" + item);
                sleep(500);

                // Check if the player presses Enter
                if (System.in.available() > 0) {
                    scanner.nextLine(); 
                    if (item.contains("Z-MOVE")) {
                    	return true;
                    } else {
                    	return false;
                    }
                }
	        }
        } catch (IOException e) {
			e.printStackTrace();
		}
    	return false;
    }
    
    // attack roulette returns number to increase attack by
    private String attackRoulette() {
    	String item = "[---10---]";
    	try {
	        String[] rouletteItems = new String[]{"[---10---]","[---10---]","[---10---]",
								        		"[-->20<--]","[-->20<--]",
								        		"[->>50<<-]"};
	        
	        for (int i = 0; i < 10; i++) { // 20 chances
	        	
	        	//get a random 
	            item = rouletteItems[new Random().nextInt(rouletteItems.length)];

                System.out.print("\r" + item);
                sleep(400);

                // Check if the player presses Enter
                if (System.in.available() > 0) {
                    scanner.nextLine(); 
                    return item.substring(4, 6);
                }
	        }
        } catch (IOException e) {
			e.printStackTrace();
		}
    	System.out.println("");
		return "0";
    }

    private String defenseRoulette() {
    	String item = "[---10---]";
    	try {
	        String[] rouletteItems = new String[]{"[-----x-----]","[-----x-----]","[->>Evade<<-]","[->Defense<-]"};
	        
	        for (int i = 0; i < 10; i++) { // 20 chances
	        	
	        	//get a random 
	            item = rouletteItems[new Random().nextInt(rouletteItems.length)];

                System.out.print("\r" + item);
                sleep(300);

                // Check if the player presses Enter
                if (System.in.available() > 0) {
                    scanner.nextLine(); 
                    if (item.contains("Evade")) {
                    	return "evade";
                    } else if (item.contains("Defense")) {
                    	return "defense";
                    } else {
                    	return "x";
                    }
                }
	        }
        } catch (IOException e) {
			e.printStackTrace();
		}
    	System.out.println("");
		return "x";
    }
   
    // Attempt to catch a Pokémon
    private void attemptCatch(Pokemon pokemon) {
    	System.out.println("\n==Pokéball Roulette!==");
        System.out.print("Press Enter to stop the PokéBall roulette!");
        sleep(500);
        System.out.print("!");
        sleep(500);
        System.out.print("!");

        String[] pokeBallTypes = {"[Poké]", "[Great]", "[Master]", "[Ultra]"};
        int[] probabilities = {50, 30, 10, 10}; // Adjusted probabilities for balanced rarity
        Random random = new Random();
        String chosenBall = "";
        
		try {
            for (int i = 0; i < 20; i++) { // Increased to 20 chances
                // Randomize and pick a PokéBall type with balanced distribution
                String currentBall = getShuffledPokeBall(pokeBallTypes, probabilities, random);
                System.out.print("\r" + currentBall); // Display on the same line
                sleep(200);

                // Check if the player presses Enter
            
				if (System.in.available() > 0) { // This can throw IOException
				    scanner.nextLine(); // Consume Enter key
				    chosenBall = currentBall.substring(1, currentBall.length() - 1).toLowerCase(); // Get ball name
				    break;
				}
			} 
        } catch (IOException e) {
				e.printStackTrace();
		}
        
        System.out.println(); // Move to the next line after rolling ends
        // If the player didn't press Enter, the Pokémon escapes
        if (chosenBall.isEmpty()) {
            System.out.println("Time's up! The Pokémon has escaped.");
            return;
        }

        //get the pokeball object
        PokeBall chosenPokeBall = PokeBall.getPokeBallByName(chosenBall+" ball", pokeballs);
        
        System.out.println("You used a " + chosenPokeBall.getName() + "!");

        visualEnhancer.displayCaptureAnimation(chosenPokeBall, pokemon);

        if (random.nextDouble() <= chosenPokeBall.getCatchRate()) {
            System.out.println("You successfully caught " + pokemon.getName() + "!");
            playerProfile.addPokemon(pokemon);
            System.out.println(pokemon.getName() + " added to your collection!");
        } else {
            System.out.println(pokemon.getName() + " escaped!");
        }
    }
	
    // Helper method to shuffle PokéBall selection with balanced distribution
    private String getShuffledPokeBall(String[] pokeBallTypes, int[] probabilities, Random random) {
        // Create a weighted list of PokéBalls based on probabilities
        List<String> weightedBalls = new ArrayList<>();
        for (int i = 0; i < pokeBallTypes.length; i++) {
            for (int j = 0; j < probabilities[i]; j++) {
                weightedBalls.add(pokeBallTypes[i]);
            }
        }

        // Shuffle the list to randomise the appearance order
        Collections.shuffle(weightedBalls, random);

        // Return a random ball from the shuffled weighted list
        return weightedBalls.get(random.nextInt(weightedBalls.size()));
    }
    
    // Award medals
    private void awardMedals() {
        if (playerMedals.containsKey("Battle Winner")) {
            playerMedals.get("Battle Winner").incrementCount();
        } else {
            playerMedals.put("Battle Winner", new Medal("Battle Winner"));
        }
        medalsEarnedInBattle.put("Battle Winner", medalsEarnedInBattle.getOrDefault("Battle Winner", 0) + 1);

        if (enemymon1.getGrade() >= 5) { 
            if (playerMedals.containsKey("Legendary Slayer")) {
                playerMedals.get("Legendary Slayer").incrementCount();
            } else {
                playerMedals.put("Legendary Slayer", new Medal("Legendary Slayer"));
            }
            medalsEarnedInBattle.put("Legendary Slayer", medalsEarnedInBattle.getOrDefault("Legendary Slayer", 0) + 1);
        }
        if (enemymon2.getGrade() >= 5) { 
            if (playerMedals.containsKey("Legendary Slayer")) {
                playerMedals.get("Legendary Slayer").incrementCount();
            } else {
                playerMedals.put("Legendary Slayer", new Medal("Legendary Slayer"));
            }
            medalsEarnedInBattle.put("Legendary Slayer", medalsEarnedInBattle.getOrDefault("Legendary Slayer", 0) + 1);
        }
    }

    // Display medals earned in battle
    private void displayMedalsEarnedInBattle() {
        System.out.println("\n== Medals earned ==");
        if (medalsEarnedInBattle.isEmpty()) {
            System.out.println("No medals earned in this battle.");
        } else {
            for (var entry : medalsEarnedInBattle.entrySet()) {
                System.out.println(entry.getKey() + " Medal: " + entry.getValue() + " earned in this battle");
            }
        }
    }
    
    private Pokemon tradeChance(double chance, Pokemon playerTrade) {
    	if (chance <= 0.5) { // 0.5 to fail this chance
    		return playerTrade;
    	} 

		Pokemon partner;
		
		System.out.println("\n=== Trade Chance! ===");
		
		do { // get a pokemon with equal or higher grade
			partner = Course.getCourseByNumber(4).spawnRandomPokemon();
		} while (partner.getGrade() < playerTrade.getGrade());
		
		System.out.println("Trade Man: 'Would you like to trade the Pokemon you just caught with mine?' (y/n)");
		String man = """
                 ◯ /
                /||
                 /i
         """;
		System.out.println(man);
		String tradeChoice = scanner.nextLine();
		if (tradeChoice.equalsIgnoreCase("yes") || tradeChoice.equalsIgnoreCase("y")) {
			visualEnhancer.displayPokemonArt(partner);
			System.out.printf("\nTrade your %s for his %s? (y/n)\n",playerTrade.getName(),partner.getName()); 
			String tradeConfirmChoice = scanner.nextLine();
			if (tradeConfirmChoice.equalsIgnoreCase("yes") || tradeConfirmChoice.equalsIgnoreCase("y")) {
				playerTrade = partner;
			}
		}
		return playerTrade;
    }
    
    private static void sleep(int mili) {
		try {
            Thread.sleep(mili); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
	}
}
