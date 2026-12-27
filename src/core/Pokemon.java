package core;

import java.io.Serializable;

public class Pokemon implements Serializable {
    private static final long serialVersionUID = 1L; // Added for serialization
    
    private String diskNumber;
    private String name;
    private int hp;
    private int maxHp;
    private int atk;
    private int def;
    private int grade;
    private Type type;
    private Move move;
    private SpecialMove specialMove;

    // constructor without special move
    public Pokemon(String diskNumber, String name, int hp, int atk, int def, int grade, Type type, Move move) {
        this.diskNumber = diskNumber;
    	this.name = name;
        this.hp = hp;
        this.maxHp = hp; 
        this.atk = atk;
        this.def = def;
        this.grade = grade;
        this.move = move;
        this.type = type;
    }
    
    // constructor with special move
    public Pokemon(String diskNumber, String name, int hp, int atk, int def, int grade, Type type, Move move, SpecialMove specialMove) {
    	this.diskNumber = diskNumber;
    	this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.atk = atk;
        this.def = def;
        this.grade = grade;
        this.type = type;
        this.move = move;
        this.specialMove = specialMove;
    }

    // getters
    public String getDiskNumber() {
    	return diskNumber;
    }
    
    public String getName() {
        return name;
    }
    
    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAtk() {
        return atk;
    }

    public int getDef() {
        return def;
    }

    public int getGrade() {
        return grade;
    }
    
    public String getGradeStar() {
    	switch (grade) {
        case 1:
            return "★";
        case 2:
            return "★★";
        case 3:
            return "★★★";
        case 4:
            return "★★★★";
        case 5:
            return "★★★★★";
        default: 
            return "err★r";
    	}
    }

    public Type getType() {
        return type;
    }

    public Move getMove() {
    	return move;
    }
    
    public SpecialMove getSpecialMove() {
        return specialMove;
    }

    // setters
    public void setHp(int hp) {
        this.hp = Math.min(hp, maxHp); // Ensure HP does not exceed max HP
    }

    // Take Damage
    public void receiveDamage(int damage) {
        this.hp = Math.max(hp - damage, 0); // Ensure HP does not go below zero
        System.out.println(name + "'s remaining HP: " + hp);

        if (hp == 0) {
            System.out.println(name + " fainted!");
        }
    }

    // Display Pokémon Information
    public void displayInfo() {
        System.out.println("[" + getDiskNumber()
        	+ "] " + name 
            + " | HP: " + hp + "/" + maxHp
            + " | ATK: " + atk 
            + " | DEF: " + def 
            + " | Grade: " + getGradeStar()
            + " | Type: " + type.getTypeName()
            + " | Special Move: " + (specialMove != null ? specialMove.getName() : "None"));
    }

    // ToString Override
    @Override
    public String toString() {
        return name + " | HP: " + hp + "/" + maxHp + " | ATK: " + atk + " | DEF: " + def +
               " | Grade: " + getGradeStar() + " | Type: " + type.getTypeName() +
               " | Special Move: " + (specialMove != null ? specialMove.getName() : "None");
    }
}




