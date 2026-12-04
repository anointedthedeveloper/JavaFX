package application;
import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.layout.StackPane; 
import javafx.scene.paint.Color; 
import javafx.scene.shape.Rectangle; 
import javafx.stage.Stage; 
import javafx.scene.transform.*; 
 
public class JavaFXTransformationsExample extends Application { 
    public static void main(String[] args) { 
        launch(args); 
    } 
 
    @Override 
    public void start(Stage primaryStage) { 
        primaryStage.setTitle("JavaFX Transformations Example"); 
 
        Rectangle rectangle = new Rectangle(50, 50, 100, 50); 
        rectangle.setFill(Color.BLUE); 
 
        // Apply transformations 
        Translate translate = new Translate(50, 50); 
        Rotate rotate = new Rotate(30, 30, 30); 
        Scale scale = new Scale(1.5, 1.5, 75, 75); 
        Shear shear = new Shear(0.3, 0.2); 
 
        rectangle.getTransforms().addAll(translate, rotate, scale, 
shear);
        StackPane root = new StackPane(); 
        root.getChildren().add(rectangle); 
        Scene scene = new Scene(root, 300, 150); 
        primaryStage.setScene(scene); 
        primaryStage.show(); 
    } 
} 