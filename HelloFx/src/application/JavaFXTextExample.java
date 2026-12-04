package application;

import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.layout.StackPane; 
import javafx.scene.paint.Color; 
import javafx.scene.text.Font; 
import javafx.scene.text.FontPosture; 
import javafx.scene.text.FontWeight; 
import javafx.scene.text.Text; 
import javafx.stage.Stage; 
 
public class JavaFXTextExample extends Application { 
    public static void main(String[] args) { 
        launch(args); 
    } 
 
    @Override 
    public void start(Stage primaryStage) { 
        primaryStage.setTitle("JavaFX Text Example"); 
 
        // Create a Text node 
        Text text = new Text("Hello, JavaFX!"); 
 
        // Customize the font 
        Font font = Font.font("Arial", FontWeight.BOLD,  
FontPosture.ITALIC, 24); 
        text.setFont(font); 
 
        // Set text fill color 
        text.setFill(Color.BLUE); 
 
        // Set text outline color and width 
        text.setStroke(Color.YELLOW); 
        text.setStrokeWidth(5.5); 
 
        // Set text alignment         
text.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); 
 
        // Enable text wrapping 
        text.setWrappingWidth(20); 
 
        StackPane root = new StackPane(); 
        root.getChildren().add(text); 
 
        Scene scene = new Scene(root, 350, 350); 
        primaryStage.setScene(scene); 
 
        primaryStage.show(); 
    } 
}