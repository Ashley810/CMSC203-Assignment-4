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
 * JavaFX GUI for the Property Management application.
 * Allows users to input property data.
 * * @author Ashley Dewitt
 */
   
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PropertyAppFX extends VBox{
	
	private ManagementCompany mc;
	
	//GUI Components
    private TextField nameField, cityField, rentField, ownerField;
    private Button addBtn, showAllBtn, showRentBtn, exitBtn;
    private TextArea outputArea;

    public PropertyAppFX() {
    	
        // Initialize Manager company with a name and taxID
        mc = new ManagementCompany("Alliance Realty", "12345");

        // Creates the text field objects 
        nameField = new TextField();
        cityField = new TextField();
        rentField = new TextField();
        ownerField = new TextField();
        
        //Create the output area and make it so users can't type inside it
        outputArea = new TextArea();
        outputArea.setEditable(false);

        //Create the four buttons with their display text
        addBtn = new Button("Add Property");
        showAllBtn = new Button("Show All Properties");
        showRentBtn = new Button("Show Total Rent");
        exitBtn = new Button("Exit");

        // Creates a handler object to listen for any button clicks
        ButtonHandler handler = new ButtonHandler();
        
        //Tell each button to alert the handler when it gets clicked
        addBtn.setOnAction(handler);
        showAllBtn.setOnAction(handler);
        showRentBtn.setOnAction(handler);
        exitBtn.setOnAction(handler);

        // Organize the labels and text fields into horizontal rows (HBox)
        HBox r1 = new HBox(10, new Label("Property Name:"), nameField);
        HBox r2 = new HBox(10, new Label("City:"), cityField);
        HBox r3 = new HBox(10, new Label("Rent:"), rentField);
        HBox r4 = new HBox(10, new Label("Owner:"), ownerField);
        
        //Put all the buttons into one horizontal row together
        HBox r5 = new HBox(10, addBtn, showAllBtn, showRentBtn, exitBtn);
        
        // Align rows
        r1.setAlignment(Pos.CENTER);
        r2.setAlignment(Pos.CENTER);
        r3.setAlignment(Pos.CENTER);
        r4.setAlignment(Pos.CENTER);
        r5.setAlignment(Pos.CENTER);

        // Add everything to the VBox
        this.setSpacing(15); // Adds 15 pixels of space between each row
        this.setPadding(new Insets(20)); // Adds 20 pixels of "breathing room" around the edges
        this.setAlignment(Pos.CENTER); // Centers the entire VBox 
        //Add all the rows and the text area into the main VBox window
        this.getChildren().addAll(r1, r2, r3, r4, r5, outputArea);
    }

    // This is private inner class to handle the button clicks
    private class ButtonHandler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent event) {
        	// Figure out exactly which button was clicked
            Object source = event.getSource();

            if (source == addBtn) {
          
            	// pulls text from rentField and convert it to a double. 
            	//Needed to convert the string from the input field into a double do mangementCompany can use it for calculations
                double rentVal = Double.parseDouble(rentField.getText());
                
                // Create a new Property object using the data currently in the fields
                Property p = new Property(
                		nameField.getText(), 
                		cityField.getText(), 
                		rentVal, 
                		ownerField.getText());
                
             // Add property to manager; returns index if successful, -1 if full
                int index = mc.addProperty(p);

             // Provide feedback based on whether the addition worked
                if (index == -1) {
                    outputArea.appendText("Error: Management Company is full");
                } else {
                    outputArea.appendText("Property added at index " + index + "\n");
                    
                    // Clear fields so user can add another one
                    nameField.setText("");
                    cityField.setText("");
                    rentField.setText("");
                    ownerField.setText("");
                }

            } else if (source == showAllBtn) {
            	// Calls ManagementCompany's toString() which lists all properties
                outputArea.appendText(mc.toString() + "\n");

            } else if (source == showRentBtn) {
            	// Calls totalRent() and appends the result to the displa
                outputArea.appendText("Total Rent: $" +  mc.totalRent());

            } else if (source == exitBtn) {
                Platform.exit();
                System.exit(0);
            }
        }
    }
}
