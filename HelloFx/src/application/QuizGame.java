package application;

import java.nio.file.*;
import java.util.*;
import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

// Quiz Sprint: 10 timed questions. Points for right answers, bonus for speed and streaks.
// Maths questions are generated so they change every game. High scores saved to scores.txt.
// Keys 1-4 or A-D answer.
public class QuizGame extends Application {

    // question, right answer, wrong 1, wrong 2, wrong 3
    Map<String, String[][]> bank = Map.of(
        "Science", new String[][]{
            {"What gas do plants take in?", "Carbon dioxide", "Oxygen", "Nitrogen", "Hydrogen"},
            {"Which planet is closest to the Sun?", "Mercury", "Venus", "Earth", "Mars"},
            {"Which part of the cell holds DNA?", "Nucleus", "Cell wall", "Ribosome", "Membrane"},
            {"Water boils at sea level at:", "100 °C", "90 °C", "80 °C", "120 °C"},
            {"Which organ pumps blood?", "Heart", "Liver", "Lungs", "Kidney"},
            {"Unit of electric current?", "Ampere", "Volt", "Ohm", "Watt"},
            {"Chemical symbol for gold?", "Au", "Ag", "Gd", "Go"},
            {"Bones in the adult human body?", "206", "186", "226", "250"},
            {"Which cells fight infection?", "White blood cells", "Red blood cells", "Platelets", "Plasma"},
            {"Hardest natural substance?", "Diamond", "Gold", "Iron", "Quartz"}},
        "Geography", new String[][]{
            {"Capital of Nigeria?", "Abuja", "Lagos", "Kano", "Ibadan"},
            {"Longest river in Africa?", "Nile", "Niger", "Congo", "Zambezi"},
            {"Largest ocean?", "Pacific", "Atlantic", "Indian", "Arctic"},
            {"Capital of Ghana?", "Accra", "Kumasi", "Tamale", "Lomé"},
            {"Mount Kilimanjaro is in:", "Tanzania", "Kenya", "Uganda", "Ethiopia"},
            {"Largest hot desert?", "Sahara", "Kalahari", "Gobi", "Arabian"},
            {"Capital of Japan?", "Tokyo", "Osaka", "Kyoto", "Seoul"},
            {"How many continents are there?", "7", "5", "6", "8"},
            {"The Eiffel Tower is in:", "Paris", "Rome", "London", "Madrid"},
            {"Capital of Canada?", "Ottawa", "Toronto", "Vancouver", "Montreal"}},
        "Computers / Java", new String[][]{
            {"Which keyword creates an object?", "new", "create", "make", "object"},
            {"CPU stands for:", "Central Processing Unit", "Computer Personal Unit", "Core Program Unit", "Central Program Utility"},
            {"Which type holds true or false?", "boolean", "int", "char", "bit"},
            {"Which method starts a JavaFX app?", "start(Stage)", "main(Scene)", "run()", "init(Pane)"},
            {"Which is NOT an access modifier?", "internal", "public", "private", "protected"},
            {"1 byte is how many bits?", "8", "4", "16", "2"},
            {"Which loop always runs at least once?", "do-while", "for", "while", "for-each"},
            {"JavaFX layout that puts nodes in a row?", "HBox", "VBox", "StackPane", "BorderPane"},
            {"Inheritance uses which keyword?", "extends", "inherits", "implements", "super"},
            {"Which SQL command reads data?", "SELECT", "INSERT", "UPDATE", "DELETE"}});

    Path scoreFile = Paths.get("scores.txt");
    Random random = new Random();
    List<String[]> questions = new ArrayList<>();   // {question, A, B, C, D, index of right answer}
    int index, score, streak, bestStreak, correct, seconds = 15;   // 15 seconds per question
    double timeLeft;
    boolean answered;
    String subject;
    Timeline timer;

    StackPane root = new StackPane();
    Pane menuScreen, quizScreen, resultScreen;
    ComboBox<String> subjectBox = new ComboBox<>();
    TextField nameField = new TextField("Player");
    Label info = new Label(), scoreLabel = new Label(), timeLabel = new Label(), questionLabel = new Label();
    Label feedback = new Label(" "), resultTitle = new Label(), resultText = new Label();
    ProgressBar timeBar = new ProgressBar(1);
    Button[] options = new Button[4];

    @Override
    public void start(Stage stage) {
        buildMenu();
        buildQuiz();
        buildResult();
        root.getChildren().add(menuScreen);

        Scene scene = new Scene(root, 700, 480);
        var css = getClass().getResource("style.css");   // shared styles (skipped if not found)
        if (css != null) scene.getStylesheets().add(css.toExternalForm());
        scene.setOnKeyPressed(e -> {
            int choice = Math.max("1234".indexOf(e.getText()), "abcd".indexOf(e.getText().toLowerCase()));
            if (root.getChildren().contains(quizScreen) && e.getText().length() == 1 && choice >= 0) answer(choice);
        });
        stage.setTitle("Quiz Sprint");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    // ---------- Screens ----------

    void buildMenu() {
        // Left: black panel with the game name and rules
        Label tag = new Label("QUIZ SPRINT"), hero = new Label("Learn fast.\nThink faster.");
        Label rules = new Label("•  10 questions per round\n•  Faster answers earn more points\n"
                + "•  3 right in a row gives a streak bonus\n•  Press 1-4 or A-D to answer");
        tag.getStyleClass().add("muted");
        hero.getStyleClass().add("hero");
        rules.getStyleClass().add("muted");
        rules.setLineSpacing(8);
        VBox side = new VBox(24, tag, hero, rules);
        side.getStyleClass().add("side");
        side.setAlignment(Pos.CENTER_LEFT);
        side.setPadding(new Insets(60));
        side.setPrefWidth(560);

        // Right: the form
        subjectBox.getItems().addAll("Maths", "Science", "Geography", "Computers / Java", "Mixed");
        subjectBox.setValue("Maths");
        Button startBtn = new Button("Start round"), scoresBtn = new Button("High scores");
        startBtn.getStyleClass().add("primary");
        startBtn.setDefaultButton(true);
        startBtn.setOnAction(e -> startGame());
        scoresBtn.setOnAction(e -> new Alert(Alert.AlertType.INFORMATION, highScores()).showAndWait());
        for (Control c : new Control[]{nameField, subjectBox, startBtn, scoresBtn}) c.setMaxWidth(Double.MAX_VALUE);

        Label formTitle = new Label("Start a round");
        formTitle.getStyleClass().add("big");
        VBox form = new VBox(10, formTitle, field("Your name", nameField), field("Subject", subjectBox),
                startBtn, scoresBtn);
        form.setMaxWidth(380);
        form.setAlignment(Pos.CENTER_LEFT);
        StackPane right = new StackPane(form);
        HBox.setHgrow(right, Priority.ALWAYS);

        menuScreen = new HBox(side, right);
    }

    VBox field(String label, Control input) {
        Label l = new Label(label);
        l.getStyleClass().add("muted");
        return new VBox(4, l, input);
    }

    void buildQuiz() {
        Region gap1 = new Region(), gap2 = new Region();
        HBox.setHgrow(gap1, Priority.ALWAYS);
        HBox.setHgrow(gap2, Priority.ALWAYS);
        info.getStyleClass().add("muted");
        timeLabel.getStyleClass().add("muted");
        timeBar.setMaxWidth(Double.MAX_VALUE);
        timeBar.setStyle("-fx-pref-height: 8;");
        questionLabel.getStyleClass().add("question");
        questionLabel.setWrapText(true);
        questionLabel.setMinHeight(60);

        // 2 x 2 answer buttons
        HBox row1 = new HBox(8), row2 = new HBox(8);
        for (int i = 0; i < 4; i++) {
            int k = i;
            options[i] = new Button();
            options[i].getStyleClass().add("option");
            options[i].setMaxWidth(Double.MAX_VALUE);
            options[i].setPrefHeight(100);
            options[i].setWrapText(true);
            options[i].setOnAction(e -> answer(k));
            HBox.setHgrow(options[i], Priority.ALWAYS);
            (i < 2 ? row1 : row2).getChildren().add(options[i]);
        }

        VBox quiz = new VBox(14, new HBox(info, gap1, scoreLabel, gap2, timeLabel), timeBar, questionLabel, row1, row2, feedback);
        quiz.setMaxSize(1000, Region.USE_PREF_SIZE);   // keeps buttons a sensible size on big screens
        quizScreen = new StackPane(quiz);
        quizScreen.setPadding(new Insets(24));
    }

    void buildResult() {
        resultTitle.getStyleClass().add("big");
        resultText.setStyle("-fx-font-family: Consolas; -fx-font-size: 14px;");
        Button again = new Button("Play again"), menu = new Button("Menu");
        again.getStyleClass().add("primary");
        again.setOnAction(e -> startGame());
        menu.setOnAction(e -> root.getChildren().setAll(menuScreen));
        VBox result = new VBox(14, resultTitle, resultText, new HBox(8, again, menu));
        result.setMaxSize(620, Region.USE_PREF_SIZE);
        resultScreen = new StackPane(result);
    }

    // ---------- Game ----------

    void startGame() {
        subject = subjectBox.getValue();
        index = score = streak = bestStreak = correct = 0;
        questions.clear();

        String[] subjects = {"Maths", "Science", "Geography", "Computers / Java"};
        Map<String, List<String[]>> pools = new HashMap<>();
        for (int i = 0; i < 10; i++) {
            String s = subject.equals("Mixed") ? subjects[random.nextInt(4)] : subject;
            if (s.equals("Maths")) { questions.add(mathQuestion()); continue; }
            List<String[]> pool = pools.computeIfAbsent(s, k -> {
                List<String[]> copy = new ArrayList<>(List.of(bank.get(k)));
                Collections.shuffle(copy);
                return copy;
            });
            String[] q = pool.remove(0);
            questions.add(shuffle(q[0], q[1], q[2], q[3], q[4]));
        }
        root.getChildren().setAll(quizScreen);
        showQuestion();
    }

    String[] mathQuestion() {
        int max = 60;
        int a = random.nextInt(max) + 1, b = random.nextInt(max) + 1, ans;
        String text;
        switch (random.nextInt(4)) {
            case 0 -> { ans = a + b; text = a + " + " + b; }
            case 1 -> { ans = Math.abs(a - b); text = Math.max(a, b) + " − " + Math.min(a, b); }
            case 2 -> { a = random.nextInt(12) + 2; b = random.nextInt(12) + 2; ans = a * b; text = a + " × " + b; }
            default -> { b = random.nextInt(11) + 2; ans = random.nextInt(12) + 1; text = (ans * b) + " ÷ " + b; }
        }
        Set<Integer> wrong = new LinkedHashSet<>();
        while (wrong.size() < 3) {
            int w = ans + random.nextInt(21) - 10;
            if (w != ans && w >= 0) wrong.add(w);
        }
        Integer[] w = wrong.toArray(new Integer[0]);
        return shuffle("What is " + text + " ?", "" + ans, "" + w[0], "" + w[1], "" + w[2]);
    }

    String[] shuffle(String question, String right, String w1, String w2, String w3) {
        List<String> opts = new ArrayList<>(List.of(right, w1, w2, w3));
        Collections.shuffle(opts);
        return new String[]{question, opts.get(0), opts.get(1), opts.get(2), opts.get(3), "" + opts.indexOf(right)};
    }

    void showQuestion() {
        String[] q = questions.get(index);
        answered = false;
        info.setText("Question " + (index + 1) + " of 10  ·  " + subject);
        scoreLabel.setText("Score " + score);
        questionLabel.setText(q[0]);
        for (int i = 0; i < 4; i++) {
            options[i].setText("ABCD".charAt(i) + "    " + q[i + 1]);
            options[i].setDisable(false);
            options[i].getStyleClass().removeAll("correct", "wrong");
        }
        feedback.setText(" ");
        feedback.getStyleClass().removeAll("good", "bad");
        timeBar.getStyleClass().remove("low");

        timeLeft = seconds;
        if (timer != null) timer.stop();
        timer = new Timeline(new KeyFrame(Duration.millis(100), e -> {
            timeLeft -= 0.1;
            timeBar.setProgress(timeLeft / seconds);
            timeLabel.setText(String.format("%.1f s", Math.max(0, timeLeft)));
            if (timeLeft < seconds * 0.3 && !timeBar.getStyleClass().contains("low")) timeBar.getStyleClass().add("low");
            if (timeLeft <= 0) answer(-1);
        }));
        timer.setCycleCount(Animation.INDEFINITE);
        timer.play();
    }

    void answer(int choice) {
        if (answered) return;
        answered = true;
        timer.stop();
        String[] q = questions.get(index);
        int right = Integer.parseInt(q[5]);
        for (Button b : options) b.setDisable(true);
        options[right].getStyleClass().add("correct");

        if (choice == right) {
            streak++;
            correct++;
            bestStreak = Math.max(bestStreak, streak);
            int points = 10
                       + (int) Math.round(10 * Math.max(0, timeLeft) / seconds)   // speed bonus
                       + (streak >= 3 ? 5 : 0);                                     // streak bonus
            score += points;
            feedback.setText("Correct  +" + points + (streak >= 3 ? "  (streak " + streak + ")" : ""));
            feedback.getStyleClass().add("good");
        } else {
            streak = 0;
            if (choice >= 0) options[choice].getStyleClass().add("wrong");
            feedback.setText((choice < 0 ? "Time up. " : "Not quite. ") + "The answer is " + q[right + 1]);
            feedback.getStyleClass().add("bad");
        }
        scoreLabel.setText("Score " + score);

        PauseTransition pause = new PauseTransition(Duration.millis(choice == right ? 800 : 1800));
        pause.setOnFinished(e -> { if (++index < 10) showQuestion(); else finish(); });
        pause.play();
    }

    void finish() {
        String name = nameField.getText().isBlank() ? "Player" : nameField.getText().trim();
        try {
            Files.writeString(scoreFile, name + "\t" + score + "\t" + subject + "\n",
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (Exception ignored) { }
        int percent = correct * 10;
        String grade = percent >= 90 ? "A" : percent >= 75 ? "B" : percent >= 60 ? "C" : percent >= 45 ? "D" : "F";
        resultTitle.setText(percent >= 70 ? "Well done, " + name : "Keep practising, " + name);
        resultText.setText(String.format("Score        %d%nCorrect      %d of 10 (%d%%)%nGrade        %s%nBest streak  %d%n%nTOP 10%n%s",
                score, correct, percent, grade, bestStreak, highScores()));
        root.getChildren().setAll(resultScreen);
    }

    String highScores() {
        List<String[]> rows = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(scoreFile)) rows.add(line.split("\t"));
        } catch (Exception ignored) { }
        rows.removeIf(r -> r.length != 3);
        rows.sort((x, y) -> Integer.parseInt(y[1]) - Integer.parseInt(x[1]));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(10, rows.size()); i++)
            sb.append(String.format("%2d. %-12s %5s  %s%n", i + 1, rows.get(i)[0], rows.get(i)[1], rows.get(i)[2]));
        return rows.isEmpty() ? "No scores yet." : sb.toString();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
