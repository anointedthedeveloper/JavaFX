package application;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.*;
import javafx.util.Duration;

// Media player: open files / links, drag and drop, playlist (saved), shuffle, repeat, speed, volume
// Keys: Space play/pause, Left/Right skip 5s, N next, P previous, M mute, F full screen
public class MusicPlay extends Application {

    List<String[]> tracks = new ArrayList<>();   // {path, name}
    Path saveFile = Paths.get("playlist.txt");
    MediaPlayer player;
    MediaView mediaView = new MediaView();
    int current = -1;
    boolean seeking;
    Random random = new Random();
    Stage stage;

    Label title = new Label("Nothing playing"), status = new Label("Open a file or drop one here");
    Label timeNow = new Label("0:00"), timeTotal = new Label("0:00"), art = new Label("\u266B");
    Button playBtn = new Button("Play");
    ToggleButton repeatBtn = new ToggleButton("Repeat"), shuffleBtn = new ToggleButton("Shuffle"), muteBtn = new ToggleButton("Mute");
    Slider progress = new Slider(0, 1, 0), volume = new Slider(0, 1, 0.7);
    ComboBox<String> speed = new ComboBox<>();
    ListView<String> list = new ListView<>();
    StackPane display = new StackPane(art);

    @Override
    public void start(Stage stage) {
        this.stage = stage;

        // Header
        Label heading = new Label("Media Player");
        heading.getStyleClass().add("heading");
        Button open = new Button("Open files"), link = new Button("Add link");
        open.getStyleClass().add("primary");
        open.setOnAction(e -> openFiles());
        link.setOnAction(e -> addLink());
        Region gap1 = new Region();
        HBox.setHgrow(gap1, Priority.ALWAYS);
        HBox header = new HBox(8, heading, gap1, link, open);
        header.getStyleClass().add("header");

        // Library
        Label libTitle = new Label("LIBRARY");
        libTitle.getStyleClass().add("muted");
        list.setPlaceholder(new Label("No tracks yet"));
        list.setOnMouseClicked(e -> { if (e.getClickCount() == 2) playIndex(list.getSelectionModel().getSelectedIndex()); });
        Button remove = new Button("Remove"), clear = new Button("Clear");
        remove.setOnAction(e -> remove(list.getSelectionModel().getSelectedIndex()));
        clear.setOnAction(e -> { while (!tracks.isEmpty()) remove(0); });
        VBox.setVgrow(list, Priority.ALWAYS);
        VBox library = new VBox(8, libTitle, list, new HBox(6, remove, clear));
        library.getStyleClass().add("library");
        library.setPrefWidth(260);

        // Display + info
        art.getStyleClass().add("art");
        display.getStyleClass().add("display");
        mediaView.setPreserveRatio(true);
        mediaView.fitWidthProperty().bind(display.widthProperty());
        mediaView.fitHeightProperty().bind(display.heightProperty());
        display.setOnMouseClicked(e -> { if (e.getClickCount() == 2) stage.setFullScreen(!stage.isFullScreen()); });
        VBox.setVgrow(display, Priority.ALWAYS);
        title.getStyleClass().add("title");
        status.getStyleClass().add("muted");

        // Progress bar
        HBox.setHgrow(progress, Priority.ALWAYS);
        progress.setOnMousePressed(e -> seeking = true);
        progress.setOnMouseReleased(e -> { if (player != null) player.seek(Duration.seconds(progress.getValue())); seeking = false; });
        HBox progressRow = new HBox(8, timeNow, progress, timeTotal);
        progressRow.setAlignment(Pos.CENTER);

        // Controls
        Button prev = new Button("Prev"), stop = new Button("Stop"), next = new Button("Next");
        playBtn.getStyleClass().add("primary");
        playBtn.setPrefWidth(75);
        prev.setOnAction(e -> previous());
        playBtn.setOnAction(e -> togglePlay());
        stop.setOnAction(e -> { if (player != null) player.stop(); });
        next.setOnAction(e -> next());
        muteBtn.setOnAction(e -> { if (player != null) player.setMute(muteBtn.isSelected()); });
        speed.getItems().addAll("0.5x", "1x", "1.25x", "1.5x", "2x");
        speed.setValue("1x");
        speed.setOnAction(e -> setSpeed());
        volume.setPrefWidth(100);
        volume.valueProperty().addListener((o, a, v) -> { if (player != null) player.setVolume(v.doubleValue()); });
        Region gap2 = new Region();
        HBox.setHgrow(gap2, Priority.ALWAYS);
        HBox controls = new HBox(6, prev, playBtn, stop, next, shuffleBtn, repeatBtn, gap2, speed, muteBtn, volume);
        controls.setAlignment(Pos.CENTER_LEFT);

        VBox center = new VBox(10, display, new VBox(2, title, status), progressRow, controls);
        center.setPadding(new Insets(12));

        BorderPane root = new BorderPane(center, header, null, null, library);

        // Drag and drop files into the window
        root.setOnDragOver(e -> { if (e.getDragboard().hasFiles()) e.acceptTransferModes(TransferMode.COPY); });
        root.setOnDragDropped(e -> { e.getDragboard().getFiles().forEach(this::addFile); e.setDropCompleted(true); });

        Scene scene = new Scene(root, 1050, 650);
        var css = getClass().getResource("style.css");   // shared styles (skipped if not found)
        if (css != null) scene.getStylesheets().add(css.toExternalForm());
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case SPACE -> togglePlay();
                case RIGHT -> skip(5);
                case LEFT -> skip(-5);
                case N -> next();
                case P -> previous();
                case M -> muteBtn.fire();
                case F -> stage.setFullScreen(!stage.isFullScreen());
                default -> { }
            }
        });

        stage.setTitle("Media Player");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        loadPlaylist();
        if (tracks.isEmpty()) {
            tracks.add(new String[]{"https://v1.pinimg.com/videos/mc/720p/42/8e/f4/428ef43003f48f7bcb7fe11fd2ce809f.mp4", "My Video"});
            tracks.add(new String[]{"C:/Users/anoin/Downloads/Flight_Facilities_-_Crave_You_feat._Giselle_(mp3.pm).mp3", "Crave You"});
            tracks.add(new String[]{"C:/Users/anoin/Downloads/Mockingbird [9kznlAwE-8o].mp3", "Mockingbird"});
        }
        current = 0;
        load(false);
    }

    // ---------- Adding tracks ----------

    void openFiles() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Media", "*.mp3", "*.mp4", "*.m4a", "*.wav", "*.aac"));
        List<File> files = fc.showOpenMultipleDialog(stage);
        if (files != null) files.forEach(this::addFile);
    }

    void addFile(File f) {
        addTrack(f.getAbsolutePath(), f.getName().replaceFirst("\\.[^.]+$", ""));
    }

    void addLink() {
        TextInputDialog d = new TextInputDialog();
        d.setHeaderText(null);
        d.setContentText("Media URL:");
        d.showAndWait().ifPresent(url -> addTrack(url.trim(), url.substring(url.lastIndexOf('/') + 1)));
    }

    void addTrack(String path, String name) {
        tracks.add(new String[]{path, name});
        savePlaylist();
        if (tracks.size() == 1) { current = 0; load(true); } else refreshList();
    }

    // ---------- Playing ----------

    void load(boolean autoPlay) {
        if (player != null) { player.dispose(); player = null; }
        refreshList();
        if (current < 0 || current >= tracks.size()) return;
        String path = tracks.get(current)[0];
        title.setText(tracks.get(current)[1]);
        try {
            String url = path.startsWith("http") ? path : new File(path).toURI().toString();
            if (!path.startsWith("http") && !new File(path).exists()) { status.setText("File not found"); return; }
            boolean video = path.toLowerCase().matches(".*\\.(mp4|m4v|flv)(\\?.*)?$");
            display.getChildren().setAll(video ? mediaView : art);

            player = new MediaPlayer(new Media(url));
            mediaView.setMediaPlayer(player);
            player.setVolume(volume.getValue());
            player.setMute(muteBtn.isSelected());
            status.setText("Loading...");
            player.setOnReady(() -> {
                timeTotal.setText(format(player.getTotalDuration()));
                progress.setMax(player.getTotalDuration().toSeconds());
                setSpeed();
                status.setText((video ? "Video" : "Audio") + "  ·  " + (current + 1) + " of " + tracks.size());
                if (autoPlay) player.play();
            });
            player.currentTimeProperty().addListener((o, a, t) -> {
                if (!seeking) progress.setValue(t.toSeconds());
                timeNow.setText(format(t));
            });
            player.statusProperty().addListener((o, a, s) -> playBtn.setText(s == MediaPlayer.Status.PLAYING ? "Pause" : "Play"));
            player.setOnEndOfMedia(() -> { if (repeatBtn.isSelected()) player.seek(Duration.ZERO); else next(); });
            player.setOnError(() -> status.setText("Cannot play: " + player.getError().getMessage()));
        } catch (Exception ex) {
            status.setText("Cannot load: " + ex.getMessage());
        }
    }

    void togglePlay() {
        if (player == null) { load(true); return; }
        if (player.getStatus() == MediaPlayer.Status.PLAYING) player.pause(); else player.play();
    }

    void next() {
        if (tracks.isEmpty()) return;
        current = shuffleBtn.isSelected() ? random.nextInt(tracks.size()) : (current + 1) % tracks.size();
        load(true);
    }

    void previous() {
        if (tracks.isEmpty()) return;
        if (player != null && player.getCurrentTime().toSeconds() > 3) { player.seek(Duration.ZERO); return; }
        current = (current - 1 + tracks.size()) % tracks.size();
        load(true);
    }

    void playIndex(int i) {
        if (i < 0) return;
        current = i;
        load(true);
    }

    void skip(double s) {
        if (player != null) player.seek(player.getCurrentTime().add(Duration.seconds(s)));
    }

    void setSpeed() {
        if (player != null) player.setRate(Double.parseDouble(speed.getValue().replace("x", "")));
    }

    // ---------- Playlist ----------

    void remove(int i) {
        if (i < 0) return;
        tracks.remove(i);
        if (i == current) {
            current = -1;
            if (player != null) { player.dispose(); player = null; }
            title.setText("Nothing playing");
            display.getChildren().setAll(art);
        } else if (i < current) current--;
        savePlaylist();
        refreshList();
    }

    void refreshList() {
        list.getItems().clear();
        for (int i = 0; i < tracks.size(); i++)
            list.getItems().add((i == current ? "\u25B6  " : "     ") + tracks.get(i)[1]);
    }

    void savePlaylist() {
        StringBuilder sb = new StringBuilder();
        for (String[] t : tracks) sb.append(t[0]).append('\t').append(t[1]).append('\n');
        try { Files.writeString(saveFile, sb); } catch (IOException ignored) { }
    }

    void loadPlaylist() {
        try {
            for (String line : Files.readAllLines(saveFile)) {
                String[] p = line.split("\t");
                if (p.length == 2) tracks.add(p);
            }
        } catch (IOException ignored) { }
    }

    static String format(Duration d) {
        int s = (int) d.toSeconds();
        return String.format("%d:%02d", s / 60, s % 60);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
