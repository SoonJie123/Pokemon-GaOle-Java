package core;

import java.io.Serializable;

public class SpecialMove implements Serializable {
    private static final long serialVersionUID = 1L; // For serialization compatibility
    private String name;
    private Type type;

    // constructor
    public SpecialMove(String name, Type type) {
        this.name = name;
        this.type = type;
    }

    // getter for Name
    public String getName() {
        return name;
    }
    
    public Type getType() {
    	return type;
    }
    
    // override toString for better debug output
    @Override
    public String toString() {
        return name;
    }
}
