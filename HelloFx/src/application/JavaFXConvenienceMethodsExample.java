package application;
import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.control.Button; 
import javafx.scene.layout.StackPane; 
import javafx.stage.Stage; 
 
public class JavaFXConvenienceMethodsExample extends Application { 
    public static void main1(String[] args) { 
        launch(args); 
    } 
 
    @Override 
    public void start(Stage primaryStage) { 
        primaryStage.setTitle("JavaFX Convenience MethodsExample"); 
 
        Button clickButton = new Button("Click Me"); 
 
        // Before click (Using convenience method) 
        clickButton.setOnAction(event -> { 
            clickButton.setText("Clicked!"); 
        }); 
 
        StackPane root = new StackPane(); 
        root.getChildren().add(clickButton); 
        primaryStage.setScene(new Scene(root, 300, 200)); 
        primaryStage.show(); 
    } 
 
    public static void main(String[] args) { 
        launch(args); 
    } 
} 