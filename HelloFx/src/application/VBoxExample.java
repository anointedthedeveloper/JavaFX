package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VBoxExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox vbox = new VBox(10);

        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();
        Label headerLabel2 = new Label("Displaying My header");
        HBox header2 = new HBox();
        header2.getChildren().add(headerLabel2);
        Label ageLabel = new Label("Age:");
        TextField ageField = new TextField();

        Label headerLabel = new Label("Info");
        HBox header = new HBox();
        header.getChildren().add(headerLabel);

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        VBox formVBox = new VBox(10);
        formVBox.getChildren().addAll(emailLabel, emailField);

        vbox.getChildren().addAll(nameLabel, nameField, ageLabel, ageField, header, formVBox, header2																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																												);

        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("VBox Example");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
