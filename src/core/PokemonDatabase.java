package core;

import java.util.ArrayList;

public class PokemonDatabase {
	
    public static Pokemon createPokemonByName(String name) {
    	switch (name) {
	    	case "mewtwo":
	    		return createMewtwo();
	    	case "rayquaza":
	    		return createRayquaza();
	    	case "greninja":
	    		return createGreninja();
	    	case "golem":
	    		return createGolem();
	    	case "volcanion":
	    		return createVolcanion();
	    	case "latios":
	    		return createLatios();
	    	case "moltres":
	    		return createMoltres();
	    	case "charizard":
	    		return createCharizard();
	    	case "pikachu1":
	    		return createPikachu1();
	    	case "lucario":
	    		return createLucario();
	    	case "tyranitar":
	    		return createTyranitar();
	    	case "blaziken":
	    		return createBlaziken();
	    	case "lapras":
	    		return createLapras();
	    	case "garchomp":
	    		return createGarchomp();
	    	case "jolteon":
	    		return createJolteon();
	    	case "snorlax":
	    		return createSnorlax();
	    	case "popplio":
	    		return createPopplio();
	    	case "litten":
	    		return createLitten();
	    	case "rowlet":
	    		return createRowlet();
	    	case "incineroar":
	    		return createIncineroar();
	    	case "gyarados":
	    		return createGyarados();
	    	case "blastoise":
	    		return createBlastoise();
	    	case "bulbasaur":
	    		return createBulbasaur();
	    	case "charmander":
	    		return createCharmander();
	    	case "squirtle":
	    		return createSquirtle();
	    	case "pikachu2":
	    		return createPikachu2();
	    	case "pikachu3":
	    		return createPikachu3();
	    	default:
	    		return null;
    	}
    }
    
    
    // specialmove are z-moves (doesn't match irl card)
    
    private static Pokemon createMewtwo() {
    	return new Pokemon("02-036", "Mewtwo", 162, 155, 93, 5, new Type("Psychic"), new Move("Psystrike", new Type("Psychic")), new SpecialMove("Shattered Psyche", new Type("Psychic")));
    }
    
    private static Pokemon createRayquaza() {
    	return new Pokemon("GR3-066", "Rayquaza", 214, 203, 123, 5, new Type("Dragon/Flying"), new Move("Dragon Ascent", new Type("Flying")));
    }
    
    private static Pokemon createGreninja() {
    	return new Pokemon("02-042", "Greninja", 129, 98, 70, 5, new Type("Water/Dark"), new Move("Water Shuriken", new Type("Water")), new SpecialMove("Black Hole Eclipse", new Type("Dark")));
    }
    
    private static Pokemon createGolem() {
    	return new Pokemon("UL4-036", "Golem", 137, 122, 132, 3, new Type("Rock/Ground"), new Move("Stone Edge", new Type("Rock")));
    }
    
    private static Pokemon createVolcanion() {
    	return new Pokemon("01-055", "Volcanion", 134, 132, 121, 5, new Type("Fire/Water"), new Move("Steam Eruption", new Type("Water")), new SpecialMove("Bloom Doom", new Type("Grass")));
    }
    
    private static Pokemon createLatios() {
    	return new Pokemon("UL4-053", "Latios", 171, 166, 104, 5, new Type("Dragon/Psychic"), new Move("Luster Purge", new Type("Psychic")), new SpecialMove("Devastating Drake", new Type("Dragon")));
    }
    
    private static Pokemon createMoltres() {
    	return new Pokemon("GR3-061", "Moltres", 203, 177, 129, 5, new Type("Fire/Flying"), new Move("Fire Blast", new Type("Fire")), new SpecialMove("Inferno Overdrive", new Type("Fire")));
    }
    
    private static Pokemon createCharizard() {
    	return new Pokemon("01-088", "Charizard", 117, 96, 70, 4, new Type("Fire/Flying"), new Move("Flare Blitz", new Type("Fire")));
    }
    
    private static Pokemon createPikachu1() {
    	return new Pokemon("01-041", "Pikachu", 74, 60, 50, 3, new Type("Electric"), new Move("Thunderbolt", new Type("Electric")));
    }
    
    private static Pokemon createLucario() {
    	return new Pokemon("01-048", "Lucario", 110, 101, 63, 4, new Type("Fighting/Steel"), new Move("Aura Sphere", new Type("Fighting")), new SpecialMove("All-Out Pummeling", new Type("Fighting")));
    }
    
    private static Pokemon createTyranitar() {
    	return new Pokemon("UL5-035", "Tyranitar", 178, 155, 128, 5, new Type("Rock/Dark"), new Move("Crunch", new Type("Dark")), new SpecialMove("Continental Crush", new Type("Rock")));
    }
    
    private static Pokemon createBlaziken() {
    	return new Pokemon("GR2-008","Blaziken", 160, 144, 86, 4, new Type("Fire/Fighting"), new Move("Blaze Kick", new Type("Fire")));
    }
    
    private static Pokemon createLapras() {
    	return new Pokemon("03-018", "Lapras", 146, 69, 65, 4, new Type("Water/Ice"), new Move("Ice Beam", new Type("Ice")));
    }
    
    private static Pokemon createGarchomp() {
    	return new Pokemon("02-034", "Garchomp", 126, 101, 75, 4, new Type("Dragon/Ground"), new Move("Dragon Claw", new Type("Dragon")), new SpecialMove("Tectonic Rage", new Type("Ground")));
    }
    
    private static Pokemon createJolteon() {
    	return new Pokemon("05-008", "Jolteon", 88, 79, 45, 4, new Type("Electric"), new Move("Thunder Shock", new Type("Electric")), new SpecialMove("Gigavolt Havoc", new Type("Electric")));
    }
    
    private static Pokemon createSnorlax() {
    	return new Pokemon("03-033", "Snorlax", 194, 101, 62, 4, new Type("Normal"), new Move("Body Slam", new Type("Normal")), new SpecialMove("Pulverizing Pancake", new Type("Normal")));
    }
    
    private static Pokemon createPopplio() {
    	return new Pokemon("03-009", "Popplio", 62, 39, 33, 1, new Type("Water"), new Move("Water Gun", new Type("Water")));
    }
    
    private static Pokemon createLitten() {
    	return new Pokemon("03-005", "Litten", 59, 36, 25, 1, new Type("Fire"), new Move("Ember", new Type("Fire")));
    }
    
    private static Pokemon createRowlet() {
    	return new Pokemon("03-001", "Rowlet", 71, 33, 33, 1, new Type("Grass/Flying"), new Move("Leafage", new Type("Grass")));
    }
    
    private static Pokemon createIncineroar() {
    	return new Pokemon("03-007", "Incineroar", 120, 65, 73, 3, new Type("Fire/Dark"), new Move("Flamethrower", new Type("Fire")));
    }
    
    private static Pokemon createGyarados() {
    	return new Pokemon("01-044", "Gyarados", 114, 95, 61, 3, new Type("Water/Flying"), new Move("Waterfall", new Type("Water")));
    }
    
    private static Pokemon createBlastoise() {
    	return new Pokemon("01-012", "Blastoise", 118, 76, 39, 4, new Type("Water"), new Move("Hydro Pump", new Type("Water")), new SpecialMove("Hydro Vortex", new Type("Water")));
    }
    
    private static Pokemon createBulbasaur() {
    	return new Pokemon("01-001", "Bulbasaur", 55, 28, 28, 1, new Type("Grass"), new Move("Vine Whip", new Type("Grass")));
    }
    
    private static Pokemon createCharmander() {
    	return new Pokemon("01-005", "Charmander", 52, 33, 25, 1, new Type("Fire"), new Move("Ember", new Type("Fire")));
    }
    
    private static Pokemon createSquirtle() {
    	return new Pokemon("01-009", "Squirtle", 55, 29, 36, 1, new Type("Water"), new Move("Water Gun", new Type("Water")));
    }
    
    private static Pokemon createPikachu2() {
    	return new Pokemon("01-040", "Pikachu", 61, 38, 29, 2, new Type("Electric"), new Move("Quick Attack", new Type("Normal")));
    }
    
    private static Pokemon createPikachu3() {
    	return new Pokemon("03-035", "Pikachu", 200, 49, 40, 4, new Type("Electric"), new Move("Thunderbolt", new Type("Electric")), new SpecialMove("Gigavolt Havoc", new Type("Electric")));
    }
    
    public static ArrayList<Pokemon> createEveryPokemon(){
    	ArrayList<Pokemon> pokemons = new ArrayList<>();
    	pokemons.add(createMewtwo());
        pokemons.add(createRayquaza());
        pokemons.add(createGreninja());
        pokemons.add(createGolem());
        pokemons.add(createVolcanion());
        pokemons.add(createLatios());
        pokemons.add(createMoltres());
        pokemons.add(createCharizard());
        pokemons.add(createPikachu1());
        pokemons.add(createLucario());
        pokemons.add(createTyranitar());
        pokemons.add(createBlaziken());
        pokemons.add(createLapras());
        pokemons.add(createGarchomp());
        pokemons.add(createJolteon());
        pokemons.add(createSnorlax());
        pokemons.add(createPopplio());
        pokemons.add(createLitten());
        pokemons.add(createRowlet());
        pokemons.add(createIncineroar());
        pokemons.add(createGyarados());
        pokemons.add(createBlastoise());
        pokemons.add(createBulbasaur());
        pokemons.add(createCharmander());
        pokemons.add(createSquirtle());
        pokemons.add(createPikachu2());
        pokemons.add(createPikachu3());
        return pokemons;
    }
    
}
