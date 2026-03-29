import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ManagementCompanyStudentTest {

	@Test
    public void testAddProperty() {
        ManagementCompany mc = new ManagementCompany("Student Realty", "11111");
        Property p = new Property("Suite 100", "Rockville", 1500.0, "Owner A");
        
        // assertEquals checks if the method returns 0 for the first addition.
        // The first property added should always be stored at index 0 of the array.
        assertEquals(0, mc.addProperty(p));
    }

    @Test
    public void testTotalRent() {
    	// Initialize a company
        ManagementCompany mc = new ManagementCompany("Student Realty", "11111");
     // Add three different properties with varying rent amounts
        mc.addProperty(new Property("P1", "City1", 1000.0, "O1"));
        mc.addProperty(new Property("P2", "City2", 2000.0, "O2"));
        mc.addProperty(new Property("P3", "City3", 500.0, "O3"));
        
        
        assertEquals(3500.0, mc.totalRent(), 0.01);
    }
}
