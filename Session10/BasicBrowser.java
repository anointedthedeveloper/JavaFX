
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class BasicBrowser extends Application {

    @Override
    public void start(Stage stage) {

        TextField searchField = new TextField();
        searchField.setPromptText("Search here...");
        
        Button searchButton = new Button("Search");

        WebView browser = new WebView();

        searchButton.setOnAction(e -> {
            String search = searchField.getText();

            browser.getEngine().loadContent(
                "<html><body style='font-family:Arial; padding:20px;'>"
                + "<h1>Search Result</h1>"
                + "<p>You searched for: " + search + "</p>"
                + "</body></html>"
            );
        });

        HBox top = new HBox(10);
        top.getChildren().addAll(searchField, searchButton);

        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setCenter(browser);

        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Basic Java Browser");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
