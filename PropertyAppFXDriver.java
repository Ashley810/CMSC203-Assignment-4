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

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PropertyAppFXDriver extends Application {

    @Override
    public void start(Stage stage) {

        // Create the GUI panel (The PropertyAppFX class)
        PropertyAppFX root = new PropertyAppFX();

        // Create the scene
        Scene scene = new Scene(root, 500, 550);

        // Set up the stage
        stage.setScene(scene);
        stage.setTitle("Property Management");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}