package core;

import java.io.Serializable;

public class Score implements Serializable {
    private static final long serialVersionUID = 1L; // Added for serialization compatibility
    private int currentBattleScore;

    // Constructor
    public Score() {
        this.currentBattleScore = 0;
    }
    
    // set
    public void setScore(int n) {
    	currentBattleScore = n;
    }
    
    //get
    public int getScoreInt() {
		return currentBattleScore;
    }
    
    public void increaseScore(int points) {
        this.currentBattleScore += points;
    }

    public String toString() {
    	return String.format("Score :", currentBattleScore);
    }
   

}
