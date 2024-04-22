package fr.ubx.poo.ugarden.launcher;

import com.sun.javafx.sg.prism.NGArc;
import fr.ubx.poo.ugarden.game.*;
import javafx.geometry.Pos;

import java.io.*;
import java.io.File;
import java.util.Arrays;
import java.util.Properties;

public class GameLauncher {
    final char EOL = 'x';

    private int levels;
    private MapLevel[] mapLevels;

    private GameLauncher() {
    }

    public static GameLauncher getInstance() {
        return LoadSingleton.INSTANCE;
    }

    private int integerProperty(Properties properties, String name, int defaultValue) {
        return Integer.parseInt(properties.getProperty(name, Integer.toString(defaultValue)));
    }

    private boolean booleanProperty(Properties properties, String name, boolean defaultValue) {
        return Boolean.parseBoolean(properties.getProperty(name, Boolean.toString(defaultValue)));
    }

    private Configuration getConfiguration(Properties properties) {

        // Load parameters
        int hornetMoveFrequency = integerProperty(properties, "hornetMoveFrequency", 1);
        int gardenerEnergy = integerProperty(properties, "gardenerEnergy", 100);
        int energyBoost = integerProperty(properties, "energyBoost", 50);
        int energyRecoverDuration = integerProperty(properties, "energyRecoverDuration", 1);
        int diseaseDuration = integerProperty(properties, "diseaseDuration", 5);

        return new Configuration(gardenerEnergy, energyBoost, hornetMoveFrequency, energyRecoverDuration, diseaseDuration);
    }

    public Game load(String string, int lvl, Game[] gameTab) {
        int largeur = string.indexOf(EOL) ;
        int hauteur = (string.length()/largeur)+1;
        MapLevel result = new MapLevel(largeur-1, hauteur);
        for (int i = 0; i<largeur-1;i++) {
            for (int j = 0; j<hauteur;j++) {
                result.set(i,j,MapEntity.fromCode(string.charAt(i*(largeur+1)+j)));
                System.out.println(Arrays.deepToString(result.getGrid()));
            }
        }
        Properties emptyConfig = new Properties();
        Position gardenerPosition;
        if(lvl == 1){
            gardenerPosition =  new Position(lvl,result.getGardenerPosition().x(), result.getGardenerPosition().y());
        }else{
            gardenerPosition =  new Position(lvl,result.getDoorPosition().x(),result.getDoorPosition().y()) ;
        }
        Position door_pos = result.getDoorPosition();
        if (gardenerPosition == null)
            throw new RuntimeException("Gardener not found");
        Configuration configuration = getConfiguration(emptyConfig);
        World world = new World(lvl);
        Game game = new Game(world, configuration, gardenerPosition);
        game.world().setCurrentLevel(lvl);
        game.setGameTab(gameTab);
        game.setDoor_pos(door_pos);
        Map level = new Level(game, lvl, result);
        world.put(lvl, level);
        return game;
    }

    public Game loadCompressed(String string, int lvl, Game[] gameTab) {
        int largeur = string.indexOf(EOL);
        int hauteur = (string.length() / largeur) + 1;
        MapLevel result = new MapLevel(largeur - 1, hauteur);
        StringBuilder decompressedString = new StringBuilder();
        int i = 0;
        while (i < string.length()) {
            char current = string.charAt(i);
            if (Character.isDigit(current)) {
                int count = Character.getNumericValue(current);
                char rep = string.charAt(i - 1);
                for (int k = 0; k < count - 1; k++) {
                    decompressedString.append(rep);
                }
            } else {
                decompressedString.append(current);
            }
            i++;
        }
        return load(decompressedString.toString(), lvl, gameTab);
    }

    public Game load() {
        Properties emptyConfig = new Properties();
        MapLevel mapLevel = new MapLevelDefault();
        Position gardenerPosition = mapLevel.getGardenerPosition();
        Position door_pos = mapLevel.getDoorPosition();
        if (gardenerPosition == null)
            throw new RuntimeException("Gardener not found");
        Configuration configuration = getConfiguration(emptyConfig);
        World world = new World(1);
        Game game = new Game(world, configuration, gardenerPosition);
        game.setDoor_pos(door_pos);
        Map level = new Level(game, 1, mapLevel);
        world.put(1, level);
        return game;
    }

    private static class LoadSingleton {
        static final GameLauncher INSTANCE = new GameLauncher();
    }

}
