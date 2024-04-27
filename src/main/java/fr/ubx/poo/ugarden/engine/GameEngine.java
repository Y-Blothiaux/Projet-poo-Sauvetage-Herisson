    /*
     * Copyright (c) 2020. Laurent Réveillère
     */

    package fr.ubx.poo.ugarden.engine;

    import fr.ubx.poo.ugarden.game.Direction;
    import fr.ubx.poo.ugarden.game.Game;
    import fr.ubx.poo.ugarden.go.decor.OpenDoor;
    import fr.ubx.poo.ugarden.go.personage.Gardener;
    import fr.ubx.poo.ugarden.view.*;
    import javafx.animation.AnimationTimer;
    import javafx.application.Platform;
    import javafx.scene.Group;
    import javafx.scene.Scene;
    import javafx.scene.layout.Pane;
    import javafx.scene.layout.StackPane;
    import javafx.scene.paint.Color;
    import javafx.scene.text.Font;
    import javafx.scene.text.Text;
    import javafx.scene.text.TextAlignment;
    import javafx.stage.Stage;

    import java.util.*;
    import static fr.ubx.poo.ugarden.view.ImageResource.INSECTICIDE;


    public final class GameEngine {

        private static AnimationTimer gameLoop;
        private final Game game;
        private final Gardener gardener;
        private final List<Sprite> sprites = new LinkedList<>();
        private final Set<Sprite> cleanUpSprites = new HashSet<>();
        private final Stage stage;
        private final Pane layer = new Pane();
        private StatusBar statusBar;
        private Input input;

        public GameEngine(Game game, final Stage stage) {
            this.stage = stage;
            this.game = game;
            this.gardener = game.getGardener();
            initialize();
            buildAndSetGameLoop();
        }

        public void spawning() {
            // La fonction spawning permet de gérer les spawns des nouveaux frelons et les insecticides ainsi que de gérer leurs sprites
            if (game.isNewhornet()) {
                for(int i=0; i<game.getNestPos().size(); i++) {
                    sprites.add(new SpriteHornet(this.layer, game.getHornets().get(game.getHornets().size() - (i+1))));

                    ImageResourceFactory factory = ImageResourceFactory.getInstance();
                    sprites.add(new Sprite(this.layer, factory.get(INSECTICIDE), game.getInsecticides().get(game.getInsecticides().size() - (i+1))));
                    game.setNewhornet(false);
                }
            }
        }


        private void initialize() {
            // LLa fonction initialise permet d'initialiser la game et ses sprites, la taille de l'écran
            Group root = new Group();

            int height = game.world().getGrid().height();
            int width = game.world().getGrid().width();
            int sceneWidth = width * ImageResource.size;
            int sceneHeight = height * ImageResource.size;
            Scene scene = new Scene(root, sceneWidth, sceneHeight + StatusBar.height);
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/css/application.css")).toExternalForm());

            stage.setScene(scene);
            stage.setResizable(false);
            stage.sizeToScene();
            stage.hide();
            stage.show();

            input = new Input(scene);
            root.getChildren().add(layer);
            statusBar = new StatusBar(root, sceneWidth, sceneHeight);

            // Create sprites
            int currentLevel = game.world().currentLevel();

            for (var decor : game.world().getGrid().values()) {
                sprites.add(SpriteFactory.create(layer, decor));
                decor.setModified(true);
                var bonus = decor.getBonus();
                if (bonus != null) {
                    sprites.add(SpriteFactory.create(layer, bonus));
                    bonus.setModified(true);
                }
            }

            sprites.add(new SpriteGardener(layer, gardener));
        }

        void buildAndSetGameLoop() {
            // La buildAndSetGameLoop fait effect de boucle en arrière plan, ce qui permet le bon fonctionnement de la game
            gameLoop = new AnimationTimer() {
                public void handle(long now) {
                    checkLevel();

                    // Check keyboard actions
                    processInput();

                    // Do actions
                    update(now);
                    checkCollision();

                    // Graphic update
                    cleanupSprites();
                    render();

                    //Hornets
                    spawning();
                    for (int i = 0; i <= game.getHornets().size()-1; i++) {
                        game.getHornets().get(i).update(now);
                    }

                    for (int i = 0; i <= game.getInsecticides().size()-1; i++) {
                        game.getInsecticides().get(i).updateTimer(now);
                        if(game.getInsecticides().get(i).getPosition()==gardener.getPosition()){
                            game.world().getGrid().remove(gardener.getPosition());
                        }
                    }

                    statusBar.update(game);
                }
            };
        }


        private void checkLevel() {
            //LLa fonction checkLevel permet de vérifier si  l'attribut isSwitchLevelRequested est true, si oui, on change pour le level suivant
            if (game.isSwitchLevelRequested()) {
                game.clearSwitchLevel();
                gameLoop.stop();
                GameEngine engine = new GameEngine(game.getGameTab()[game.world().currentLevel()], stage);
                engine.start();
            }
        }

        private void checkCollision() {
            //La fonction checkCollision permet de vérifier si le jardinier touche un frelon
            for (int i = 0; i <= game.getHornets().size()-1; i++) {
                if(game.getHornets().get(i).getPosition().equals(gardener.getPosition())&&!game.getHornets().get(i).isDeleted()){
                    game.getHornets().get(i).remove();
                    if(gardener.getInsecticideNumb()>0){
                        gardener.loseInsecticide();
                    }
                    else {
                        gardener.hurt(20);
                    }
                }
            }
        }

        private void processInput() {
            // La fonction processInput permet de récupérer les mouvements demandés par le joueur et le retransmettre au jardinier
            if (input.isExit()) {
                gameLoop.stop();
                Platform.exit();
                System.exit(0);
            } else if (input.isMoveDown()) {
                gardener.requestMove(Direction.DOWN);
            } else if (input.isMoveLeft()) {
                gardener.requestMove(Direction.LEFT);
            } else if (input.isMoveRight()) {
                gardener.requestMove(Direction.RIGHT);
            } else if (input.isMoveUp()) {
                gardener.requestMove(Direction.UP);
            }
            input.clear();
        }

        private void showMessage(String msg, Color color) {
            // La fonction showMessage permet d'afficher un message à la place de la game comme quand on gagne ou perd
            Text waitingForKey = new Text(msg);
            waitingForKey.setTextAlignment(TextAlignment.CENTER);
            waitingForKey.setFont(new Font(60));
            waitingForKey.setFill(color);
            StackPane root = new StackPane();
            root.getChildren().add(waitingForKey);
            Scene scene = new Scene(root, 400, 200, Color.WHITE);
            stage.setScene(scene);
            input = new Input(scene);
            stage.show();
            new AnimationTimer() {
                public void handle(long now) {
                    processInput();
                }
            }.start();
        }



        private void update(long now) {
            // La fonction update permet d'effectuer plusieurs tests tout au long de la game pour vérifier plein de paramètres
            game.world().getGrid().values().forEach(decor -> decor.update(now));
            gardener.update(now);
            game.updateNest(now);

            if (gardener.getEnergy() < 0) {
                gameLoop.stop();
                showMessage("Perdu!", Color.RED);
            }
            if (gardener.isWon()) {
                gameLoop.stop();
                showMessage("Gagné !", Color.GREEN);
            }
            if (gardener.getIsKey()){
                game.world().getGrid().remove(game.getDoor_pos());
                game.world().getGrid().set(game.getDoor_pos(), new OpenDoor(game.getDoor_pos()));
            }
            if(game.world().currentLevel() == 1){
                if (game.comparePos()){
                    game.requestSwitchLevel(2);

                }
            }

        }

        public void cleanupSprites() {
            // La fonction cleanupSprites permet de supprimer tous les sprites de la game quand on change de level
            sprites.forEach(sprite -> {
                if (sprite.getGameObject().isDeleted()) {
                    cleanUpSprites.add(sprite);
                }
            });
            cleanUpSprites.forEach(Sprite::remove);
            sprites.removeAll(cleanUpSprites);
            cleanUpSprites.clear();
        }

        private void render() {
            sprites.forEach(Sprite::render);
        }

        public void start() {
            gameLoop.start();
        }
    }