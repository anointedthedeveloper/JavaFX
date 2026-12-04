package application;
import javafx.application.Application; 
import javafx.scene.Scene; 
import javafx.scene.control.Label; 
import javafx.scene.layout.VBox; 
import javafx.stage.Stage; 
public class HelloWorldJavaFX extends Application { 
    @Override 
    public void start(Stage primaryStage) { 
        // Create a Label with the text "Hello, JavaFX!" 
        Label label1 = new Label("How to learn JavaFX or rather what is javaFx"); 
        Label label2 = new Label("OverView of JavaDX");
        Label label3 = new Label("JavaFX is a powerful software framework for creating and delivering rich desktop applications with \r\n"+ "Java. It provides a modern and feature-rich Graphical User Interface (GUI) toolkit for Java developers. \r\n"+ "JavaFX also allows developers to build cross-platform applications with a highly interactive and \r\n"+ "visually appealing user interface. ");
        Label label4 = new Label("Why use JavaFX");
        Label label5 = new Label("Rich User Interface, Cross Platform compatability and so on");
        // Create a VBox layout and add the Label to it 
        VBox root = new VBox(); 
        root.getChildren().add(label1); 
        root.getChildren().add(label2);
        root.getChildren().add(label3);
        root.getChildren().add(label4);
        root.getChildren().add(label5);
        
 
        // Create a Scene with the VBox as its root 
        Scene scene = new Scene(root, 1440, 720); 
 
        // Set the Scene on the Stage (window) 
        primaryStage.setScene(scene); 
 
        // Set the title of the Stage 
        primaryStage.setTitle("JavaFX Hello World"); 
 
        // Show the Stage 
        primaryStage.show(); 
    } 
 
    public static void main(String[] args) { 
        // Launch the JavaFX application 
        launch(args); 
    } 
}
