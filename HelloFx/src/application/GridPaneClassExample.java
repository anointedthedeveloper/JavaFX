
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class GridPaneClassExample extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create a BorderPane
        BorderPane borderPane = new BorderPane();

        // Create a GridPane
        GridPane gridPane = new GridPane();

        // Add buttons
        gridPane.add(new Button("Button 1"), 0, 0);
        gridPane.add(new Button("Button 2"), 1, 0);
        gridPane.add(new Button("Button 3"), 0, 1);

        // Put GridPane inside BorderPane
        borderPane.setCenter(gridPane);

        // Create scene
        Scene scene = new Scene(borderPane, 400, 300);

        primaryStage.setScene(scene);
        primaryStage.setTitle("BorderPane Example");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
