package core;

import java.io.Serializable;

public class Move implements Serializable {
	private static final long serialVersionUID = 1L; // For serialization compatibility
    private String name;
    private Type type;

    // Constructor
    public Move(String n, Type t) {
        name = n;
        type = t;
    }

    // getter
    public String getName() {
        return name;
    }
    
    public Type getType() {
    	return type;
    }
    
    public String toString() {
        return String.format("Move name: %s | Type: %s", name,type);
    }
}
