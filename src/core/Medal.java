package core;

import java.io.Serializable;

public class Medal implements Serializable {
    private static final long serialVersionUID = 1L; // For serialization compatibility
    private String medalType;
    private int count;

    // Constructor
    public Medal(String medalType) {
        if (medalType == null || medalType.isEmpty()) {
            throw new IllegalArgumentException("Medal type cannot be null or empty.");
        }
        this.medalType = medalType;
        this.count = 1; // Start with one medal
    }

    // Method to increment the medal count
    public void incrementCount() {
        this.count++;
    }

    // Method to display medal information
    public void displayMedal() {
        System.out.printf("%s Medal: %d earned%n", medalType, count);
    }

    // Getter for medal type
    public String getMedalType() {
        return medalType;
    }

    // Getter for count
    public int getCount() {
        return count;
    }

    // Method to reset medal count (useful for debugging or resetting state)
    public void resetCount() {
        this.count = 0;
    }

    // Method to update the count directly (useful for restoring state)
    public void setCount(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count cannot be negative.");
        }
        this.count = count;
    }

    // Override equals and hashCode for proper comparison in collections
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Medal medal = (Medal) obj;
        return medalType.equals(medal.medalType);
    }

    @Override
    public int hashCode() {
        return medalType.hashCode();
    }

    // Override toString for better debug output
    @Override
    public String toString() {
        return medalType + " Medal: " + count + " earned";
    }

    // Static method to validate medal type (optional, useful for predefined types)
    public static boolean isValidMedalType(String type) {
        return type != null && !type.isEmpty(); // Extend with specific validation if needed
    }
}





