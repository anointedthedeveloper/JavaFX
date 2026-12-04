package application;

import java.util.*;
import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.util.Duration;

// Shape Shift: click a shape and the shape in the middle transforms into it.
// Free Play: just transform shapes. Challenge: make the shape asked for before time runs out.
// Keys 1-7 pick a shape.
public class ShapeGame extends Application {

    String[] names = {"Circle", "Square", "Triangle", "Diamond", "Pentagon", "Hexagon", "Star"};
    String currentName = "Circle", target;
    Shape current;
    StackPane stage = new StackPane();
    Label message = new Label("Click a shape to transform"), targetLabel = new Label();
    Label scoreLabel = new Label(), timeLabel = new Label(), countLabel = new Label("Transforms: 0");
    int transforms, score, best, lives;
    double timeLeft;
    boolean challenge, busy;
    Timeline timer;
    Random random = new Random();

    @Override
    public void start(Stage window) {

        // Shape buttons with a small picture of each shape
        HBox picker = new HBox(8);
        picker.setAlignment(Pos.CENTER);
        for (String name : names) {
            Button b = new Button(name, makeShape(name, 14, Color.web("#1a1a1a")));
            b.setContentDisplay(ContentDisplay.TOP);
            b.setPrefSize(104, 76);
            b.setOnAction(e -> pick(name));
            picker.getChildren().add(b);
        }

        // Top bar
        Label title = new Label("Shape Shift");
        title.getStyleClass().add("heading");
        ToggleButton free = new ToggleButton("Free Play"), chal = new ToggleButton("Challenge");
        ToggleGroup modes = new ToggleGroup();
        free.setToggleGroup(modes);
        chal.setToggleGroup(modes);
        free.setSelected(true);
        free.setOnAction(e -> { free.setSelected(true); freePlay(); });
        chal.setOnAction(e -> { chal.setSelected(true); startChallenge(); });
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        HBox top = new HBox(8, title, gap, scoreLabel, timeLabel, countLabel, free, chal);
        top.getStyleClass().add("header");
        top.setAlignment(Pos.CENTER_LEFT);
        for (Label l : new Label[]{scoreLabel, timeLabel, countLabel}) l.setMinWidth(Region.USE_PREF_SIZE);
        scoreLabel.setPadding(new Insets(0, 14, 0, 0));
        timeLabel.setPadding(new Insets(0, 14, 0, 0));
        countLabel.setPadding(new Insets(0, 14, 0, 0));

        // Middle: target + big shape
        targetLabel.getStyleClass().add("big");
        message.getStyleClass().add("muted");
        stage.setMinHeight(300);
        VBox.setVgrow(stage, Priority.ALWAYS);
        current = makeShape(currentName, 170, Color.web("#1a1a1a"));
        stage.getChildren().add(current);

        VBox center = new VBox(10, targetLabel, stage, message, picker);
        center.setAlignment(Pos.CENTER);
        center.setPadding(new Insets(16, 16, 32, 16));

        Scene scene = new Scene(new BorderPane(center, top, null, null, null), 900, 600);
        var css = getClass().getResource("style.css");   // shared styles (skipped if not found)
        if (css != null) scene.getStylesheets().add(css.toExternalForm());
        scene.setOnKeyTyped(e -> {
            int k = "1234567".indexOf(e.getCharacter());
            if (k >= 0) pick(names[k]);
        });

        window.setTitle("Shape Shift");
        window.setScene(scene);
        window.setMaximized(true);
        window.show();
        freePlay();
    }

    // ---------- Shapes ----------

    Shape makeShape(String name, double r, Color fill) {
        Shape s = switch (name) {
            case "Circle" -> new Circle(r);
            case "Square" -> new Rectangle(r * 1.7, r * 1.7);
            case "Triangle" -> polygon(3, r, r);
            case "Diamond" -> polygon(4, r, r);
            case "Pentagon" -> polygon(5, r, r);
            case "Hexagon" -> polygon(6, r, r);
            default -> polygon(5, r, r * 0.45);   // star = 10 points, inner ones closer
        };
        s.setFill(fill);
        return s;
    }

    // Regular polygon (or star when inner radius is smaller)
    Polygon polygon(int sides, double outer, double inner) {
        Polygon p = new Polygon();
        boolean star = inner != outer;
        int points = star ? sides * 2 : sides;
        for (int i = 0; i < points; i++) {
            double radius = star && i % 2 == 1 ? inner : outer;
            double angle = Math.toRadians(-90 + 360.0 * i / points);
            p.getPoints().addAll(radius * Math.cos(angle), radius * Math.sin(angle));
        }
        return p;
    }

    // ---------- Transform animation ----------

    void pick(String name) {
        if (busy || name.equals(currentName)) {
            if (!busy) message.setText("It is already a " + name.toLowerCase());
            return;
        }
        busy = true;
        Color colour = challenge ? Color.web("#1a1a1a") : Color.hsb(random.nextInt(360), 0, random.nextDouble() * 0.5);

        // Shrink and spin the old shape away, then grow the new one in
        ParallelTransition out = new ParallelTransition(spin(current, 0, 180), scale(current, 1, 0));
        out.setOnFinished(e -> {
            Shape next = makeShape(name, 170, colour);
            next.setScaleX(0);
            next.setScaleY(0);
            stage.getChildren().setAll(next);
            current = next;
            ParallelTransition in = new ParallelTransition(spin(next, -180, 0), scale(next, 0, 1));
            in.setOnFinished(f -> busy = false);
            in.play();
        });
        out.play();

        String from = currentName;
        currentName = name;
        countLabel.setText("Transforms: " + ++transforms);
        if (challenge) checkAnswer(name);
        else message.setText(from + " → " + name);
    }

    RotateTransition spin(Shape s, double from, double to) {
        RotateTransition r = new RotateTransition(Duration.millis(220), s);
        r.setFromAngle(from);
        r.setToAngle(to);
        return r;
    }

    ScaleTransition scale(Shape s, double from, double to) {
        ScaleTransition t = new ScaleTransition(Duration.millis(220), s);
        t.setFromX(from); t.setFromY(from);
        t.setToX(to); t.setToY(to);
        return t;
    }

    // ---------- Game modes ----------

    void freePlay() {
        challenge = false;
        if (timer != null) timer.stop();
        targetLabel.setText(" ");
        scoreLabel.setText("");
        timeLabel.setText("");
        message.setText("Click a shape (or press 1-7) to transform");
    }

    void startChallenge() {
        challenge = true;
        score = 0;
        lives = 3;
        timeLeft = 30;
        newTarget();
        message.setText("Make the shape shown. 30 seconds, 3 lives.");
        if (timer != null) timer.stop();
        timer = new Timeline(new KeyFrame(Duration.millis(100), e -> {
            timeLeft -= 0.1;
            timeLabel.setText(String.format("%.0f s", Math.max(0, timeLeft)));
            if (timeLeft <= 0) endChallenge("Time is up!");
        }));
        timer.setCycleCount(Animation.INDEFINITE);
        timer.play();
        updateScore();
    }

    void newTarget() {
        do { target = names[random.nextInt(names.length)]; } while (target.equals(currentName));
        targetLabel.setText("Make a " + target.toUpperCase());
    }

    void checkAnswer(String picked) {
        if (picked.equals(target)) {
            score++;
            timeLeft += 1;                       // small time bonus
            message.setText("Correct! +1 second");
            newTarget();
        } else {
            lives--;
            message.setText("That is a " + picked.toLowerCase() + ", not a " + target.toLowerCase());
            if (lives == 0) endChallenge("Out of lives!");
        }
        updateScore();
    }

    void updateScore() {
        scoreLabel.setText("Score " + score + "   Lives " + "●".repeat(Math.max(0, lives)));
    }

    void endChallenge(String reason) {
        timer.stop();
        challenge = false;
        best = Math.max(best, score);
        targetLabel.setText(reason);
        message.setText("You scored " + score + "  ·  Best " + best + "  ·  Click Challenge to play again");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
