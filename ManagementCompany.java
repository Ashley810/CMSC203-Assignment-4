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
 * Manages a collection of Property objects using an array.
 * Handles adding properties, calculating total rent.
 * * @author Ashley Dewitt
 */

public class ManagementCompany {

	    // Constant for max number of properties
	    public static final int MAX_PROPERTIES = 5;

	    // Fields
	    private String name;
	    private String taxId;
	    private Property[] properties;
	    private int propertyCount;

	    /**
	     * Parameterized constructor
	     * @param name Name of the management company
	     * @param taxId Tax ID of the company
	     */
	    public ManagementCompany(String name, String taxId) {
	        this.name = name;
	        this.taxId = taxId;
	        this.properties = new Property[MAX_PROPERTIES];
	        this.propertyCount = 0;
	    }

	    /**
	     * Copy constructor for deep copying a management company.
	     * @param other The company to copy.
	     */
	    public ManagementCompany(ManagementCompany other) {
	        this.name = other.name;
	        this.taxId = other.taxId;
	        this.properties = new Property[MAX_PROPERTIES];
	        this.propertyCount = other.propertyCount;
	        
	       
	        for (int i = 0; i < other.propertyCount; i++) {
	            this.properties[i] = new Property(other.properties[i]); // deep copy
	        }
	    }

	    /**
	     * Adds a property to the management list.
	     * @param p The property to add.
	     * @return The index of the added property, or -1 if the list is full.
	     */
	    public int addProperty(Property p) {
	        if (propertyCount >= MAX_PROPERTIES) {
	            return -1; // array full
	        }

	        properties[propertyCount] = new Property(p); // deep copy
	        propertyCount++;
	        return propertyCount - 1;
	    }

	    /**
	     * Calculates the sum of rent for all properties.
	     * @return Total rent amount.
	     */
	    public double totalRent() {
	        double total = 0.0;
	        for (int i = 0; i < propertyCount; i++) {
	            total += properties[i].getRentAmount();
	        }
	        return total;
	    }

	    /** @return current number of properties added */
	    public int getPropertyCount() {
	        return propertyCount;
	    }

	    /** @return company name */
	    public String getName() {
	        return name;
	    }

	    /** @return company tax ID */
	    public String getTaxId() {
	        return taxId;
	    }

	    /**
	     * Retrieves a property at a specific index.
	     * @param index The array index.
	     * @return The Property object, or null if index is invalid.
	     */
	    public Property getProperty(int index) {
	        if (index < 0 || index >= propertyCount) {
	            return null;
	        }
	        return properties[index];
	    }

	    /**
	     * @return A formatted report of the company and all properties.
	     */
	    @Override
	    public String toString() {
	        String result = "Management Company: " + name + "\n" +
	                        "Tax ID: " + taxId + "\n" +
	                        "Properties:\n";

	        for (int i = 0; i < propertyCount; i++) {
	            result += properties[i].toString() + "\n";
	        }

	        result += "Total Rent: " + totalRent();

	        return result;
	    }
}
