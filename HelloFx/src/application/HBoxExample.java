package application;

import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.control.Button; 
import javafx.scene.layout.HBox; 
import javafx.stage.Stage; 
 
public class HBoxExample extends Application { 
 
    @Override 
    public void start(Stage primaryStage) { 
        // Create an HBox 
        HBox hbox = new HBox(); 
 
        // Create buttons to add to the HBox 
        Button button1 = new Button("Button 1"); 
        Button button2 = new Button("Button 2"); 
        Button button3 = new Button("Button 3"); 
 
        // Add buttons to the HBox 
        hbox.getChildren().addAll(button1, button2, button3); 
 
        // Create a scene and set it in the stage 
        Scene scene = new Scene(hbox, 300, 200); 
        primaryStage.setScene(scene); 
 
        // Set the stage title and show it 
        primaryStage.setTitle("HBox Example"); 
        primaryStage.show(); 
    } 
 
    public static void main(String[] args) { 
        launch(args); 
    } 
}