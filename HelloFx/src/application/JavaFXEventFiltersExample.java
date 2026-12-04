package application;
import javafx.application.Application; 
import javafx.event.EventHandler; 
import javafx.scene.Scene; 
import javafx.scene.control.Button; 
import javafx.scene.input.MouseEvent; 
import javafx.scene.layout.StackPane; 
import javafx.stage.Stage; 
public class JavaFXEventFiltersExample extends Application { 
    public static void main(String[] args) { 
launch(args); 
    } 
    @Override 
    public void start(Stage primaryStage) { 
primaryStage.setTitle("JavaFX Event Filters Example"); 
Button clickButton = new Button("Click Me"); 
// Add an event filter before the click 
clickButton.addEventFilter(MouseEvent.MOUSE_CLICKED, new 
EventHandler<MouseEvent>() { 
@Override 
public void handle(MouseEvent event) { 
System.out.println("Event filter before click"); 
} 
}); 
// Add an event handler after the click 
clickButton.setOnMouseClicked(event -> { 
System.out.println("Event handler after click"); 
}); 
StackPane root = new StackPane(); 
root.getChildren().add(clickButton); 
primaryStage.setScene(new Scene(root, 300, 200)); 
primaryStage.show(); 
    } 
} 