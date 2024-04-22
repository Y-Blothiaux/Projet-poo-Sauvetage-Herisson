package fr.ubx.poo.ugarden.launcher;

import fr.ubx.poo.ugarden.game.*;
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
        System.out.println(string);
        int largeur = string.indexOf(EOL) ;
        int hauteur = (string.length()/largeur)+1;
        System.out.println(hauteur);
        System.out.println(largeur);
        MapLevel result = new MapLevel(largeur-1, hauteur);
        for (int i = 0; i<largeur-1;i++) {
            for (int j = 0; j<hauteur;j++) {
                result.set(i,j,MapEntity.fromCode(string.charAt(i*(largeur+1)+j)));
            }
        }
        Properties emptyConfig = new Properties();
        Position gardenerPosition =  new Position(lvl,result.getGardenerPosition().x(), result.getGardenerPosition().y());;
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

    public Game loadCompressed(String string, int lvl) {
        System.out.println(string);
        int largeur = string.indexOf(EOL) ;
        int hauteur = (string.length()/largeur);
        System.out.println(hauteur);
        System.out.println(largeur);
        MapLevel result = new MapLevel(largeur, hauteur);
        for (int i = 0; i< hauteur;i++) {
            for (int j = 0; j< largeur;j++) {
                char current = string.charAt(i*(largeur+1)+j);
                if (Character.isDigit(current)) {
                    int count = Character.getNumericValue(current);
                    char rep = string.charAt(i-1);
                    for(int k=0;k<count-1;k++){
                        i++;
                        if(i==hauteur){i=0; j++;}
                        result.set(i,j,MapEntity.fromCode(rep));
                    }
                }
                else {
                        System.out.println(string.charAt(i*(largeur+1)+j));
                        result.set(i,j,MapEntity.fromCode(current));
                    }
                }
            }
            Properties emptyConfig = new Properties();
            Position gardenerPosition = result.getGardenerPosition();
            Position door_pos = result.getDoorPosition();
            if (gardenerPosition == null)
                throw new RuntimeException("Gardener not found");
            Configuration configuration = getConfiguration(emptyConfig);
            World world = new World(lvl);
            Game game = new Game(world, configuration, gardenerPosition);
            game.setDoor_pos(door_pos);
            Map level = new Level(game, lvl, result);
            world.put(lvl, level);
            return game;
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

    public Game loadLVL2() {
        Properties emptyConfig = new Properties();
        MapLevel mapLevel = new MapLevel2();
        Position gardenerPosition = new Position(2,mapLevel.getGardenerPosition().x(), mapLevel.getGardenerPosition().y());
        Position door_pos = mapLevel.getDoorPosition();
        if (gardenerPosition == null)
            throw new RuntimeException("Gardener not found");
        Configuration configuration = getConfiguration(emptyConfig);
        World world = new World(2);
        world.setCurrentLevel(2);
        Game game = new Game(world, configuration, gardenerPosition);
        game.setDoor_pos(door_pos);
        Map level = new Level(game, 2, mapLevel);
        world.put(2, level);
        return game;
    }

    private static class LoadSingleton {
        static final GameLauncher INSTANCE = new GameLauncher();
    }

}
