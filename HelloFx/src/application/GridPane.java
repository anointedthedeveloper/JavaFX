package application;
import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.control.Button; 
import javafx.scene.layout.BorderPane; 
import javafx.stage.Stage;
public class GridPane extends Application { 
	 
    @Override 
    public void start(Stage primaryStage) { 
        // Create a BorderPane 
        BorderPane borderPane = new BorderPane();
 
        // Add UI elements to their respective regions 
        GridPane gridPane = new GridPane(); 
        gridPane.add(new Button("Button 1"), 0, 0); 
        gridPane.add(new Button("Button 2"), 1, 0); 
        gridPane.add(new Button("Button 3"), 0, 1); 
 
        // Create a scene and set it in the stage 
        Scene scene = new Scene(borderPane, 400, 300); 
        primaryStage.setScene(scene); 
 
        // Set the stage title and show it 
        primaryStage.setTitle("BorderPane Example"); 
        primaryStage.show(); 
    } 
 
    public static void main(String[] args) { 
        launch(args); 
    } 
} 
