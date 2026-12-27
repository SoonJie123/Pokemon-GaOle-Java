package core;

import java.util.ArrayList;
import java.util.List;

public class PokeBall {
    private String name;
    private double catchRate;

    // constructor
    public PokeBall(String name, double catchRate) {
        this.name = name;
        this.catchRate = catchRate;
    }
    
    // getter for name
    public String getName() {
        return name;
    }

    public double getCatchRate() {
        return catchRate;
    }

    public String toString() {
        return name + " | Catch Rate: " + (catchRate * 100) + "%";
    }

    public static List<PokeBall> initializePokeballs() {
		List<PokeBall> pokeballs = new ArrayList<>();

	    pokeballs.add(new PokeBall("Poké Ball", 0.5));
	    pokeballs.add(new PokeBall("Great Ball", 0.7));
	    pokeballs.add(new PokeBall("Ultra Ball", 0.9));
	    pokeballs.add(new PokeBall("Master Ball", 1));
	    
		return pokeballs;
	}
    
    public static PokeBall getPokeBallByName(String name, List<PokeBall> pokeballs) {
        for (PokeBall p : pokeballs) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
   
}

