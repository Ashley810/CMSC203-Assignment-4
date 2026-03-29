/*
  * Class: CMSC203 32608
 * Instructor: Farnaz Eivazi
 * Due: 03/29/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Ashley Dewitt
/**
 * This class represents a real estate property with a name, city, rent amount, and owner.
 * This class includes constructors for creating new properties and deep copies.
 * * @author Ashley Dewitt
 */

public class Property {
    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;

    /**
     * Default Constructor
     * Initializes fields to empty strings or 0.0.
     */
    public Property() {
        this.propertyName = "";
        this.city = "";
        this.rentAmount = 0.0;
        this.owner = "";
    }

    /**
     * Parameterized Constructor
     * @param propertyName Name of the property
     * @param city City where property is located
     * @param rentAmount Monthly rent amount
     * @param owner Name of the property owner
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
    }

    /**
     * Copy Constructor
     * Creates a deep copy of another Property object.
     * @param other The property object to copy.
     */
    public Property(Property other) {
        this.propertyName = other.propertyName;
        this.city = other.city;
        this.rentAmount = other.rentAmount;
        this.owner = other.owner;
    }

    /** @return the property name */
	public String getPropertyName() {
		return propertyName;
	}
	
	/** @param propertyName the name to set */
	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}
	
	/** @return the city */
	public String getCity() {
		return city;
	}
	
	/** @param city the city to set */
	public void setCity(String city) {
		this.city = city;
	}
	
	/** @return the rent amount */
	public double getRentAmount() {
		return rentAmount;
	}

	/** @param rentAmount the rent to set */
	public void setRentAmount(double rentAmount) {
		this.rentAmount = rentAmount;
	}

	/** @return the owner name */
	public String getOwner() {
		return owner;
	}
	
	/** @param owner the owner to set */
	public void setOwner(String owner) {
		this.owner = owner;
	}
    
	/**
     * @return A string representation of the property.
     */  
    @Override
    public String toString() {
        return propertyName + "," + city + "," + owner + "," + rentAmount;
    }
}

