
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MediaPlayerExample extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Define the media source URL
    	String mediaURL = "https://v1.pinimg.com/videos/mc/720p/42/8e/f4/428ef43003f48f7bcb7fe11fd2ce809f.mp4";

        // Create a Media object
        Media media = new Media(mediaURL);

        // Create a MediaPlayer for the media
        MediaPlayer mediaPlayer = new MediaPlayer(media);

        // Create a MediaView to display the video
        MediaView mediaView = new MediaView(mediaPlayer);

        // Set video dimensions
        mediaView.setFitWidth(600);
        mediaView.setFitHeight(400);

        // Create a Runnable using a lambda expression
        Runnable playMusic = () -> mediaPlayer.play();

        // Set the Runnable as an event handler for onReady
        mediaPlayer.setOnReady(playMusic);

        // Create a layout
        StackPane root = new StackPane();
        root.getChildren().add(mediaView);

        // Create a scene
        Scene scene = new Scene(root, 600, 400);

        // Set up the stage
        primaryStage.setTitle("JavaFX Media Player");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
