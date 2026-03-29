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
  */

public class PropertyDriver {

	public static void main(String[] args) {
		// Create a ManagementCompany
        ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");

        // Create Property objects
        Property p1 = new Property("Apt 1", "Rockville", 1200.0, "Bob");
        Property p2 = new Property("Apt 2", "Rockville", 1500.0, "Carol");
        Property p3 = new Property("Apt 3", "Germantown", 1800.0, "Alice");

        // Add properties to the company
        mc.addProperty(p1);
        mc.addProperty(p2);
        mc.addProperty(p3);

        // Print company information
        System.out.println(mc.toString());
	}

}
