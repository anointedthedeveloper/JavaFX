package application;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.transform.*;

public class JavaFXTransformationsMiniGame extends Application {

    private int moveCount = 0;
    private int rotateCount = 0;
    private int scaleCount = 0;
    private int shearCount = 0;

    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("Mini Transformation Game");

        // Create rectangle
        Rectangle rectangle = new Rectangle(100, 50);
        rectangle.setFill(Color.BLUE);
        rectangle.setStroke(Color.BLACK);
        rectangle.setStrokeWidth(2);

        // Create transformations
        Translate translate = new Translate(0, 0);
        Rotate rotate = new Rotate(0);
        Scale scale = new Scale(1, 1);
        Shear shear = new Shear(0, 0);

        rectangle.getTransforms().addAll(
            translate, rotate, scale, shear
        );

        // Game instruction
        Label instruction = new Label(
            "Click the buttons to transform the rectangle!"
        );

        Label score = new Label("Transformations: 0");

        // TRANSLATE BUTTON
        Button translateBtn = new Button("Translate");
        translateBtn.setOnAction(e -> {
            translate.setX(translate.getX() + 30);
            translate.setY(translate.getY() + 50);

            moveCount++;
            score.setText("Transformations: " +
                (moveCount + rotateCount + scaleCount + shearCount));
        });

        // ROTATE BUTTON
        Button rotateBtn = new Button("Rotate");
        
        
        
        rotateBtn.setOnAction(e -> {
            rotate.setAngle(rotate.getAngle() + 15);

            rotateCount++;
            score.setText("Transformations: " +
                (moveCount + rotateCount + scaleCount + shearCount));
        });

        // SCALE BUTTON
        Button scaleBtn = new Button("Scale");
        scaleBtn.setOnAction(e -> {
            scale.setX(scale.getX() + 0.2);
            scale.setY(scale.getY() + 0.2);

            scaleCount++;
            score.setText("Transformations: " +
                (moveCount + rotateCount + scaleCount + shearCount));
        });

        // SHEAR BUTTON
        Button shearBtn = new Button("Shear");
        shearBtn.setOnAction(e -> {
            shear.setX(shear.getX() + 0.1);
            shear.setY(shear.getY() + 0.1);

            shearCount++;
            score.setText("Transformations: " +
                (moveCount + rotateCount + scaleCount + shearCount));
        });

        // RESET BUTTON
        Button resetBtn = new Button("Reset Game");
        resetBtn.setOnAction(e -> {
            translate.setX(0);
            translate.setY(0);

            rotate.setAngle(0);

            scale.setX(1);
            scale.setY(1);

            shear.setX(0);
            shear.setY(0);

            moveCount = 0;
            rotateCount = 0;
            scaleCount = 0;
            shearCount = 0;

            score.setText("Transformations: 0");
        });

        // Arrange buttons
        HBox buttons = new HBox(10);
        buttons.getChildren().addAll(
            translateBtn,
            rotateBtn,
            scaleBtn,
            shearBtn,
            resetBtn
        );

        buttons.setAlignment(
            javafx.geometry.Pos.CENTER
        );

        // Arrange game layout
        VBox root = new VBox(20);
        root.getChildren().addAll(
            instruction,
            rectangle,
            buttons,
            score
        );

        root.setAlignment(javafx.geometry.Pos.CENTER);
        root.setStyle("-fx-padding: 20; -fx-background-color: lightgray;");

        Scene scene = new Scene(root, 600, 400);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
