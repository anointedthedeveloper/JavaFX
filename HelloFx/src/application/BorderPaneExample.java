package application;
import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.control.Button; 
import javafx.scene.layout.BorderPane; 
import javafx.stage.Stage;
public class BorderPaneExample extends Application { 
	 
    @Override 
    public void start(Stage primaryStage) { 
        // Create a BorderPane 
        BorderPane borderPane = new BorderPane(); 
 
        // Create UI elements for each region 
        Button topButton = new Button("Top"); 
        Button bottomButton = new Button("Bottom"); 
        Button leftButton = new Button("Left"); 
        Button rightButton = new Button("Right"); 
        Button centerButton = new Button("Center"); 
 
        // Add UI elements to their respective regions 
        borderPane.setTop(topButton); 
        borderPane.setBottom(bottomButton); 
        borderPane.setLeft(leftButton); 
        borderPane.setRight(rightButton); 
        borderPane.setCenter(centerButton); 
 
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
