package application;
import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.control.Button;
import javafx.scene.control.Label; 
import javafx.scene.layout.VBox; 
import javafx.stage.Stage;  
public class ClickCounter extends Application { 
 
    private int count = 2; 
 
    public static void main(String[] args) { 
        launch(args); 
    } 
 
    @Override 
    public void start(Stage primaryStage) { 
        primaryStage.setTitle("JavaFX Click Counter"); 
 
        Button button = new Button("Click me!"); 
        Label label = new Label("2 count"); 
 
        button.setOnAction(e -> { 
            count++; 
            label.setText(count  + " "+		"count"); 
        }); 
 
        VBox layout = new VBox(10); 
        layout.getChildren().addAll(label, button); 
 
        Scene scene = new Scene(layout, 300, 200); 
        primaryStage.setScene(scene); 
 
        primaryStage.show(); 
    } 
} 