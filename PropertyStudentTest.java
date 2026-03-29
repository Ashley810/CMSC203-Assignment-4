import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PropertyStudentTest {

	@Test
    public void testPropertyConstructor() {
        Property p = new Property("Modern Condo", "Silver Spring", 3000.0, "John Doe");
     // Check that each getter returns exactly what was passed into the constructor
        assertEquals("Modern Condo", p.getPropertyName());
        assertEquals("Silver Spring", p.getCity());
        assertEquals(3000.0, p.getRentAmount(), 0.01);
        assertEquals("John Doe", p.getOwner());
    }

    @Test
    public void testPropertyCopyConstructor() {
    	// Create the first (original) property
        Property original = new Property("Old House", "Baltimore", 1200.0, "Jane Smith");
     // Use the copy constructor to create a second property based on the first
        Property copy = new Property(original);
        
     // Confirm that the data inside the copy matches the data in the original
        assertEquals(original.getPropertyName(), copy.getPropertyName());
        assertEquals(original.getRentAmount(), copy.getRentAmount(), 0.01);
      
    }

    @Test
    public void testPropertySetters() {
        Property p = new Property(); // Using default constructor
     // Update the fields using setter methods
        p.setPropertyName("New Name");
        p.setCity("New City");
        p.setRentAmount(1500.0);
     // Make sure the setters actually changed the values
        assertEquals("New Name", p.getPropertyName());
        assertEquals("New City", p.getCity());
        assertEquals(1500.0, p.getRentAmount(), 0.01);
    }
}
