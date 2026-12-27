package core;

import java.io.Serializable;

public class Type implements Serializable {
    private static final long serialVersionUID = 1L; // For serialization compatibility
    private String typeName;
    
    // constructor
    public Type(String typeName) {
        this.typeName = typeName;
    }

    // getter
    public String getTypeName() {
        return typeName;
    }

    public double getEffectiveness(Pokemon attacker, Pokemon defender, boolean isSpecialMove) {
    	String attackerMoveType, defenderType, firstDefenderType, secondaryDefenderType;
    	
    	
    	if (isSpecialMove) {
    		attackerMoveType = attacker.getSpecialMove().getType().getTypeName().toLowerCase();
    	}else {
    		attackerMoveType = attacker.getMove().getType().getTypeName().toLowerCase();
    	}
    	
    	defenderType = defender.getType().getTypeName().toLowerCase();
    	
        if (defenderType.contains("/")){ // if defender got 2 types
        	firstDefenderType = defenderType.split("/")[0];
        	secondaryDefenderType = defenderType.split("/")[1];
        	double a = getAttackerEffectiveness(attackerMoveType, firstDefenderType);
        	double b = getAttackerEffectiveness(attackerMoveType, secondaryDefenderType);
        	return a*b;
        	
        } else { // defender got 1 type
        	return getAttackerEffectiveness(attackerMoveType, defenderType);
        }
    }

    // override toString for better readability
    @Override
    public String toString() {
        return typeName;
    }
    
    
    private static double getAttackerEffectiveness(String attackerMoveType, String defenderType) {
    	switch(attackerMoveType) {
    	case "normal":
    		return getNormalAttackEffectiveness(defenderType);
    	case "fire":
    		return getFireAttackEffectiveness(defenderType);
    	case "water":
    		return getWaterAttackEffectiveness(defenderType);
    	case "grass":
    		return getGrassAttackEffectiveness(defenderType);
    	case "electric":
    		return getElectricAttackEffectiveness(defenderType);
    	case "ice":
    		return getIceAttackEffectiveness(defenderType);
    	case "fighting":
    		return getFightingAttackEffectiveness(defenderType);
    	case "ground":
    		return getGroundAttackEffectivness(defenderType);
    	case "flying":
    		return getFlyingAttackEffectiveness(defenderType);
    	case "psychic":
    		return getPsychicAttackEffectiveness(defenderType);
    	case "rock":
    		return getRockAttackEffectiveness(defenderType);
    	case "dragon":
    		return getDragonAttackEffectiveness(defenderType);
    	case "dark":
    		return getDarkAttackEffectiveness(defenderType);
    	case "steel":
    		return getSteelAttackEffectiveness(defenderType);
    	}
    	return 1;
    }
    
    private static double getNormalAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "rock":
    		return 0.5;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getFireAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "fire":
    		return 0.5;
    	case "water":
    		return 0.5;
    	case "grass":
    		return 2;
    	case "ice":
    		return 2;
    	case "rock":
    		return 0.5;
    	case "dragon":
    		return 0.5;
    	case "steel":
    		return 2;
    	default:
    		return 1;
    	}
    }
    
    private static double getWaterAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "fire":
    		return 2;
    	case "water":
    		return 0.5;
    	case "grass":
    		return 0.5;
    	case "ground":
    		return 2;
    	case "rock":
    		return 2;
    	case "dragon":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getGrassAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "fire":
    		return 0.5;
    	case "water":
    		return 2;
    	case "grass":
    		return 0.5;
    	case "ground":
    		return 2;
    	case "flying":
    		return 0.5;
    	case "rock":
    		return 2;
    	case "dragon":
    		return 0.5;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getElectricAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "water":
    		return 2;
    	case "grass":
    		return 0.5;
    	case "electric":
    		return 0.5;
    	case "ground":
    		return 0;
    	case "rock":
    		return 2;
    	case "dragon":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getIceAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "fire":
    		return 0.5;
    	case "water":
    		return 0.5;
    	case "grass":
    		return 2;
    	case "ice":
    		return 0.5;
    	case "ground":
    		return 2;
    	case "flying":
    		return 2;
    	case "dragon":
    		return 2;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getFightingAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "normal":
    		return 2;
    	case "ice":
    		return 2;
    	case "flying":
    		return 0.5;
    	case "psychic":
    		return 0.5;
    	case "rock":
    		return 2;
    	case "dark":
    		return 2;
    	case "steel":
    		return 2;
    	default:
    		return 1;
    	}
    }
    
    private static double getGroundAttackEffectivness(String defenderType) {
    	switch(defenderType) {
    	case "fire":
    		return 2;
    	case "grass":
    		return 0.5;
    	case "electric":
    		return 2;
    	case "flying":
    		return 0;
    	case "rock":
    		return 2;
    	case "steel":
    		return 2;
    	default:
    		return 1;
    	}
    }
    
    private static double getFlyingAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "grass":
    		return 2;
    	case "electric":
    		return 0.5;
    	case "fighting":
    		return 2;
    	case "rock":
    		return 0.5;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getPsychicAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "Fighting":
    		return 2;
    	case "psychic":
    		return 0.5;
    	case "dark":
    		return 0;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getRockAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "fire":
    		return 2;
    	case "ice":
    		return 2;
    	case "fighting":
    		return 0.5;
    	case "ground":
    		return 0.5;
    	case "flying":
    		return 2;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getDragonAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "dragon":
    		return 2;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getDarkAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "Fighting":
    		return 0.5;
    	case "psychic":
    		return 2;
    	case "dark":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
    private static double getSteelAttackEffectiveness(String defenderType) {
    	switch(defenderType) {
    	case "fire":
    		return 0.5;
    	case "water":
    		return 0.5;
    	case "electric":
    		return 0.5;
    	case "ice":
    		return 2;
    	case "rock":
    		return 2;
    	case "steel":
    		return 0.5;
    	default:
    		return 1;
    	}
    }
    
}

