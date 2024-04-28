package fr.ubx.poo.ugarden.view;

import fr.ubx.poo.ugarden.engine.GameEngine;
import fr.ubx.poo.ugarden.game.Game;
import fr.ubx.poo.ugarden.launcher.GameLauncher;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;

public class GameLauncherView extends BorderPane {
    private final FileChooser fileChooser = new FileChooser();

    public GameLauncherView(Stage stage) {
        // Create menu
        MenuBar menuBar = new MenuBar();
        Menu menuFile = new Menu("File");
        MenuItem loadItem = new MenuItem("Load from file ...");
        MenuItem defaultItem = new MenuItem("Load default configuration");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Q"));
        menuFile.getItems().addAll(
                loadItem, defaultItem, new SeparatorMenuItem(),
                exitItem);

        menuBar.getMenus().addAll(menuFile);
        this.setTop(menuBar);

        Text text = new Text("UBGarden 2024");
        text.getStyleClass().add("message");
        VBox scene = new VBox();
        scene.getChildren().add(text);
        scene.getStylesheets().add(getClass().getResource("/css/application.css").toExternalForm());
        scene.getStyleClass().add("message");
        this.setCenter(scene);

        // Load from file
        loadItem.setOnAction(e -> {
            File file = fileChooser.showOpenDialog(stage);
            if (file != null) {
                try {
                    //Préparation du fichier pour une lecture ligne par ligne
                    FileReader fileReader = new FileReader(file.getAbsolutePath());
                    BufferedReader reader = new BufferedReader(fileReader);

                    //R2cupération des infos dans les différentes lignes du fichier
                    String ligne=reader.readLine();
                    String[] mots = ligne.split(" ");
                    String level = reader.readLine();
                    String[] lvl = level.split(" ");

                    //Initialisation de notre tableau de game à remplir
                    Game[] gameTab = new Game[Integer.parseInt(lvl[2])];

                    //On remplis notre tableau game par game
                    for(int i = 0; i<Integer.parseInt(lvl[2]); i++){
                        String map = reader.readLine();
                        String[] grid = map.split(" ");
                        if (mots[2].equals("false")) {
                            gameTab[i] = GameLauncher.getInstance().load(grid[2], i+1, gameTab);
                        } else {
                            gameTab[i] = GameLauncher.getInstance().loadCompressed(grid[2], i+1, gameTab);
                        }
                    }

                    //On lance le jeu sur la première game
                    GameEngine engine = new GameEngine(gameTab[0], stage);
                    engine.start();
                }
                catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        //Chargement de la game par défaut
        defaultItem.setOnAction(e -> {
            Game game = GameLauncher.getInstance().load();
            GameEngine engine = new GameEngine(game, stage);
            engine.start();
        });

        // Exit
        exitItem.setOnAction(e -> System.exit(0));

    }


}
