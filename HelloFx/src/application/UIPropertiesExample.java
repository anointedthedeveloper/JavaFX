
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class UIPropertiesExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Initial Text");
        Button button = new Button("Click Me");

        // Add event handling for the button. When the button is
        // clicked, the label's text should change

        button.setOnAction(e -> {
            // Change the text property
            label.setText("New Text");
        });

        // Add a listener to the text property
        label.textProperty().addListener((observable, oldValue, newValue) -> {
            button.setText("Button Clicked");
            button.setDisable(true);
        });

        // Create a layout for the UI controls
        VBox vbox = new VBox(10); // Vertical layout with spacing
        vbox.getChildren().addAll(label, button);

        // Create a scene
        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("UI Properties Example");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
