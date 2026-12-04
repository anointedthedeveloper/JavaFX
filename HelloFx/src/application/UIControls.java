
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UIControls extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create a Label with text
        Label label = new Label("Hello, UIControls");
        Label lagel = new Label("Hello");

        // Customize the Label's appearance
        label.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #3498db;");
        lagel.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: #3498db;");

        // Create a ComboBox
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.getItems().addAll("Option 1", "Option 2", "Option 3");
        comboBox.setOnAction(event -> {
            String selectedOption = comboBox.getValue();
            System.out.println("Selected option: " + selectedOption);
        });

        
        VBox vbox = new VBox(label, comboBox);

      
        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setScene(scene);

        
        primaryStage.setTitle("Label Example");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
