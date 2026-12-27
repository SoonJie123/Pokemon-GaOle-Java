package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Course {
    private String courseName;
    private List<Pokemon> availablePokemons; // List of Pokémon available in this course

    // constructor
    public Course(String courseName, List<Pokemon> availablePokemons) {
        this.courseName = courseName;
        this.availablePokemons = availablePokemons;
    }

    // getter 
    public String getCourseName() {
        return courseName;
    }

    // getter
    public List<Pokemon> getPokemons() {
        return availablePokemons;
    }

    // spawn a random Pokémon
    public Pokemon spawnRandomPokemon() {
        Random random = new Random();
        int range = random.nextInt(availablePokemons.size());
		return availablePokemons.get(range);
    }

    // display course details
    public void displayCourseDetails() {
        System.out.println("=== Course Info ===");
        System.out.println("Course Name: " + courseName);
        System.out.println("Available Pokémon:");
        for (Pokemon pokemon : availablePokemons) {
            System.out.println("- " + pokemon.getName() + " (Type: " + pokemon.getType().getTypeName() + ")");
        }
    }
    
    // course creator
    public static Course getCourseByNumber(int num) {
    	switch(num) {
    	case 1:
    		return getAlolaCourse();
    	case 2:
    		return getBlazingFireCourse();
    	case 3:
    		return getWaterTypesCourse();
    	case 4: 
    		return getMysteryCourse();
    	case 5:
    		return getJourneyCourse();
    	case 6:
    		return getPikachuOutbreakCourse();
    	default:
    		return getAlolaCourse();
    	}
    }
    
    // Alola Setting Off Course 
    private static Course getAlolaCourse() { // alola
        String[] alolaPokemonNames = {"popplio","litten","rowlet","incineroar"};
        List<Pokemon> alolaPokemons = new ArrayList<>();
        for (String name : alolaPokemonNames) {
        	alolaPokemons.add(PokemonDatabase.createPokemonByName(name));
        }
        return new Course("Alola Setting Off Course ", alolaPokemons);
    }
    
    // Blazing Fire Course
    private static Course getBlazingFireCourse() { // only fire types
        String[] blazingPokemonNames = {"moltres","charizard","tyranitar","volcanion","incineroar","charmander"};
        List<Pokemon> blazingPokemons = new ArrayList<>();
        for (String name : blazingPokemonNames) {
        	blazingPokemons.add(PokemonDatabase.createPokemonByName(name));
        }
        return new Course("Blazing Fire Course", blazingPokemons);
    }
    
    //Water Types One After Another Course
    private static Course getWaterTypesCourse() { // only water types
        String[] waterPokemonNames = {"greninja","volcanion","lapras","popplio","gyarados","blastoise","squirtle"};
        List<Pokemon> waterPokemons = new ArrayList<>();
        for (String name : waterPokemonNames) {
        	waterPokemons.add(PokemonDatabase.createPokemonByName(name));
        }
        return new Course("Water Types One After Another Course", waterPokemons);
    }
    
    //Mystery Course
    private static Course getMysteryCourse() { // equal chance for all pokemon
        List<Pokemon> mysteryPokemons = PokemonDatabase.createEveryPokemon(); 
        return new Course("Mystery Course", mysteryPokemons);
    }
    
    //Journey Partners Course
    private static Course getJourneyCourse() { // increased chance for some pokemon
        List<Pokemon> journeyPokemons = PokemonDatabase.createEveryPokemon();
        String[] journeyPokemonNames = {"pikachu","squirtle","charmander","bulbasaur","charizard","blastoise","pikachu","squirtle","charmander","bulbasaur","charizard","blastoise"};
        for (String name : journeyPokemonNames) {
        	journeyPokemons.add(PokemonDatabase.createPokemonByName(name));
        }
        return new Course("Journey Partners Course", journeyPokemons);
    }
    
    //Pikachu Outbreak-chu!!
    private static Course getPikachuOutbreakCourse() { //only pikachu
        String[] pikachuPokemonNames = {"pikachu1","pikachu2","pikachu3"}; 
        List<Pokemon> pikachuPokemons = new ArrayList<>();
        for (String name : pikachuPokemonNames) {
        	pikachuPokemons.add(PokemonDatabase.createPokemonByName(name));
        }
        return new Course("Pikachu Outbreak-chu!!", pikachuPokemons);
    }
}
