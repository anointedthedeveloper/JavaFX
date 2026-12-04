package application;

import java.net.URLEncoder;
import java.nio.file.*;
import java.util.*;
import javafx.application.Application;
import javafx.concurrent.Worker;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.web.*;
import javafx.stage.Stage;

// Browser: own black home page with Google search, tabs, back/forward, reload/stop, home, search from the address bar,
// loading bar, link preview, zoom, history, bookmarks (saved to bookmarks.txt)
// Keys: Ctrl+T new tab, Ctrl+W close tab, Ctrl+L address bar, Ctrl+D bookmark, F5 reload
public class Browser extends Application {

    String brand = "Browser";                              // name shown on the home page
    String search = "https://www.google.com/search?q=";    // search engine
    String home;                                    // file: link to our own home page
    Path bookmarkFile = Paths.get("bookmarks.txt");

    TabPane tabs = new TabPane();
    TextField address = new TextField();
    Button back = new Button("←"), forward = new Button("→"), reload = new Button("↻");
    ProgressBar loading = new ProgressBar(0);
    Label status = new Label(" "), zoomLabel = new Label("100%");
    Menu bookmarksMenu = new Menu("Bookmarks");
    ListView<String> history = new ListView<>();

    @Override
    public void start(Stage stage) {
        home = createHomePage();

        // Toolbar
        Button homeBtn = new Button("Home"), go = new Button("Go"), star = new Button("☆"), newTab = new Button("+");
        go.getStyleClass().add("primary");
        address.setPromptText("Search or enter address");
        HBox.setHgrow(address, Priority.ALWAYS);
        back.setOnAction(e -> move(-1));
        forward.setOnAction(e -> move(1));
        reload.setOnAction(e -> reloadOrStop());
        homeBtn.setOnAction(e -> view().getEngine().load(home));
        go.setOnAction(e -> open(address.getText()));
        address.setOnAction(e -> open(address.getText()));
        star.setOnAction(e -> addBookmark());
        newTab.setOnAction(e -> newTab(home));
        HBox toolbar = new HBox(4, back, forward, reload, homeBtn, address, go, star, newTab);
        toolbar.getStyleClass().add("toolbar");
        loading.setMaxWidth(Double.MAX_VALUE);
        loading.setPrefHeight(3);

        // Menus
        MenuItem zoomIn = new MenuItem("Zoom In"), zoomOut = new MenuItem("Zoom Out");
        MenuItem showHistory = new MenuItem("Show History"), clearHistory = new MenuItem("Clear History");
        zoomIn.setOnAction(e -> zoom(0.1));
        zoomOut.setOnAction(e -> zoom(-0.1));
        showHistory.setOnAction(e -> showHistory());
        clearHistory.setOnAction(e -> history.getItems().clear());
        MenuBar menus = new MenuBar(new Menu("View", null, zoomIn, zoomOut),
                new Menu("History", null, showHistory, clearHistory), bookmarksMenu);

        // Status bar
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        HBox statusBar = new HBox(status, gap, zoomLabel);
        statusBar.getStyleClass().add("status");

        tabs.getSelectionModel().selectedItemProperty().addListener((o, a, t) -> syncToolbar());
        tabs.getTabs().addListener((javafx.collections.ListChangeListener<Tab>) c -> {
            if (tabs.getTabs().isEmpty()) newTab(home);
        });

        BorderPane root = new BorderPane(tabs, new VBox(menus, toolbar, loading), null, statusBar, null);
        Scene scene = new Scene(root, 1100, 700);
        var css = getClass().getResource("style.css");   // shared styles (skipped if not found)
        if (css != null) scene.getStylesheets().add(css.toExternalForm());

        // Keyboard shortcuts
        Map<KeyCombination, Runnable> keys = scene.getAccelerators();
        keys.put(KeyCombination.keyCombination("Shortcut+T"), () -> newTab(home));
        keys.put(KeyCombination.keyCombination("Shortcut+W"), () -> tabs.getTabs().remove(tabs.getSelectionModel().getSelectedItem()));
        keys.put(KeyCombination.keyCombination("Shortcut+L"), () -> { address.requestFocus(); address.selectAll(); });
        keys.put(KeyCombination.keyCombination("Shortcut+D"), this::addBookmark);
        keys.put(KeyCombination.keyCombination("F5"), this::reloadOrStop);
        keys.put(KeyCombination.keyCombination("Alt+Left"), () -> move(-1));
        keys.put(KeyCombination.keyCombination("Alt+Right"), () -> move(1));

        stage.setTitle(brand);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
        loadBookmarks();
        newTab(home);
    }

    // ---------- Tabs ----------

    void newTab(String url) {
        WebView view = new WebView();
        WebEngine engine = view.getEngine();
        engine.setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0 Safari/537.36");
        Tab tab = new Tab("New Tab", view);

        engine.titleProperty().addListener((o, a, t) -> {
            if (t != null) tab.setText(t.length() > 22 ? t.substring(0, 22) + "..." : t);
        });
        engine.locationProperty().addListener((o, a, loc) -> { if (tab.isSelected()) address.setText(shown(loc)); });
        engine.getLoadWorker().progressProperty().addListener((o, a, p) -> {
            if (tab.isSelected()) loading.setProgress(p.doubleValue() >= 1 ? 0 : p.doubleValue());
        });
        engine.getLoadWorker().stateProperty().addListener((o, a, state) -> {
            if (!tab.isSelected()) return;
            boolean busy = state == Worker.State.RUNNING;
            reload.setText(busy ? "✕" : "↻");
            status.setText(busy ? "Loading..." : state == Worker.State.FAILED ? "Could not load page" : "Done");
            if (state == Worker.State.SUCCEEDED && !engine.getLocation().equals(home)) history.getItems().add(0, engine.getLocation());
            updateButtons();
        });
        engine.setOnStatusChanged(e -> { if (tab.isSelected()) status.setText(e.getData()); });  // link under mouse
        engine.setCreatePopupHandler(f -> { newTab("about:blank"); return view().getEngine(); }); // pop-ups open in a tab

        tabs.getTabs().add(tab);
        tabs.getSelectionModel().select(tab);
        if (!url.equals("about:blank")) engine.load(url);
    }

    // Address bar stays empty on the home page
    String shown(String location) {
        return location == null || location.equals(home) ? "" : location;
    }

    WebView view() {
        Tab t = tabs.getSelectionModel().getSelectedItem();
        return t == null ? null : (WebView) t.getContent();
    }

    void syncToolbar() {
        if (view() == null) return;
        address.setText(shown(view().getEngine().getLocation()));
        zoomLabel.setText(Math.round(view().getZoom() * 100) + "%");
        updateButtons();
    }

    // ---------- Navigation ----------

    void open(String text) {
        text = text.trim();
        if (text.isEmpty() || view() == null) return;
        String url = text.matches("^[a-zA-Z]+:.*") ? text
                   : text.contains(".") && !text.contains(" ") ? "https://" + text
                   : search + URLEncoder.encode(text, java.nio.charset.StandardCharsets.UTF_8);
        view().getEngine().load(url);
    }

    void move(int step) {
        WebHistory h = view().getEngine().getHistory();
        int target = h.getCurrentIndex() + step;
        if (target >= 0 && target < h.getEntries().size()) h.go(step);
    }

    void reloadOrStop() {
        WebEngine engine = view().getEngine();
        if (engine.getLoadWorker().isRunning()) engine.getLoadWorker().cancel(); else engine.reload();
    }

    void updateButtons() {
        WebHistory h = view().getEngine().getHistory();
        back.setDisable(h.getCurrentIndex() <= 0);
        forward.setDisable(h.getCurrentIndex() >= h.getEntries().size() - 1);
    }

    void zoom(double change) {
        view().setZoom(Math.max(0.3, Math.min(3, view().getZoom() + change)));
        zoomLabel.setText(Math.round(view().getZoom() * 100) + "%");
    }

    // ---------- History and bookmarks ----------

    void showHistory() {
        Stage window = new Stage();
        window.setTitle("History (double-click to open)");
        history.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && history.getSelectionModel().getSelectedItem() != null) {
                open(history.getSelectionModel().getSelectedItem());
                window.close();
            }
        });
        window.setScene(new Scene(new StackPane(history), 550, 400));
        window.show();
    }

    void addBookmark() {
        String url = view().getEngine().getLocation(), title = view().getEngine().getTitle();
        if (url == null || url.isBlank()) return;
        TextInputDialog d = new TextInputDialog(title == null ? url : title);
        d.setHeaderText(null);
        d.setContentText("Bookmark name:");
        d.showAndWait().ifPresent(name -> {
            try {
                Files.writeString(bookmarkFile, name + "\t" + url + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (Exception ignored) { }
            loadBookmarks();
        });
    }

    void loadBookmarks() {
        MenuItem add = new MenuItem("Bookmark This Page"), clear = new MenuItem("Delete All");
        add.setOnAction(e -> addBookmark());
        clear.setOnAction(e -> { try { Files.deleteIfExists(bookmarkFile); } catch (Exception ignored) { } loadBookmarks(); });
        bookmarksMenu.getItems().setAll(add, clear, new SeparatorMenuItem());
        try {
            for (String line : Files.readAllLines(bookmarkFile)) {
                String[] p = line.split("\t");
                if (p.length < 2) continue;
                MenuItem item = new MenuItem(p[0]);
                item.setOnAction(e -> open(p[1]));
                bookmarksMenu.getItems().add(item);
            }
        } catch (Exception ignored) { }
    }

    // ---------- Home page ----------

    String createHomePage() {
        String html = """
            <!DOCTYPE html><html><head><meta charset="utf-8"><title>BRAND</title><style>
              * { box-sizing: border-box; margin: 0; }
              body { background: #0b0b0b; color: #f2f2f2; font-family: 'Segoe UI', sans-serif; height: 100vh;
                     display: flex; flex-direction: column; align-items: center; justify-content: center; }
              .time { font-size: 15px; color: #8a8a8a; letter-spacing: 2px; text-transform: uppercase; }
              h1 { font-size: 86px; font-weight: 700; letter-spacing: -4px; margin: 6px 0 26px; }
              h1 span { display: inline-block; width: 22px; height: 22px; background: #f2f2f2; border-radius: 50%; margin-left: 6px; }
              form { width: min(620px, 90vw); }
              input { width: 100%; padding: 16px 22px; font-size: 17px; border: 1px solid #333; border-radius: 30px;
                      background: #161616; color: #fff; outline: none; font-family: inherit; }
              input:focus { border-color: #f2f2f2; }
              .links { display: flex; gap: 12px; margin-top: 34px; flex-wrap: wrap; justify-content: center; }
              .links a { width: 104px; padding: 16px 0; border: 1px solid #262626; border-radius: 10px; color: #d8d8d8;
                         text-decoration: none; text-align: center; font-size: 13px; }
              .links a img { display: block; width: 32px; height: 32px; margin: 0 auto 8px; }
              .links a:hover { background: #f2f2f2; color: #0b0b0b; }
              footer { position: fixed; bottom: 16px; font-size: 12px; color: #555; }
            </style></head><body>
              <div class="time" id="t"></div>
              <h1>BRAND<span></span></h1>
              <form action="https://www.google.com/search" method="get">
                <input name="q" placeholder="Search the web or type an address" autofocus autocomplete="off">
              </form>
              <div class="links">
                <a href="https://www.google.com"><img src="ICON=google.com">Google</a>
                <a href="https://www.youtube.com"><img src="ICON=youtube.com">YouTube</a>
                <a href="https://mail.google.com"><img src="https://www.gstatic.com/images/branding/product/2x/gmail_2020q4_48dp.png">Gmail</a>
                <a href="https://www.wikipedia.org"><img src="ICON=wikipedia.org">Wikipedia</a>
                <a href="https://github.com"><img src="ICON=github.com">GitHub</a>
                <a href="https://www.w3schools.com/java"><img src="ICON=w3schools.com">W3Schools</a>
              </div>
              <footer>Built with JavaFX</footer>
              <script>
                function tick() { var d = new Date();
                  document.getElementById('t').textContent = d.toLocaleDateString(undefined, {weekday:'long', day:'numeric', month:'long'})
                    + '  ·  ' + d.toLocaleTimeString([], {hour:'2-digit', minute:'2-digit'}); }
                tick(); setInterval(tick, 10000);
              </script>
            </body></html>
            """.replace("BRAND", brand).replace("ICON=", "https://www.google.com/s2/favicons?sz=64&domain=");  // site logos
        try {
            Path file = Files.createTempFile("home", ".html");
            Files.writeString(file, html);
            file.toFile().deleteOnExit();
            return file.toUri().toString();
        } catch (Exception e) {
            return "https://www.google.com";
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
