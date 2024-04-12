package fr.ubx.poo.ugarden.game;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;


public class Game {

    private final Configuration configuration;
    private final World world;
    private final Gardener gardener;
    private boolean switchLevelRequested = false;
    private int switchLevel;
    private Timer nest;

    public Game(World world, Configuration configuration, Position gardenerPosition) {
        this.configuration = configuration;
        this.world = world;
        gardener = new Gardener(this, gardenerPosition);
        this.nest=new Timer(10);
        this.nest.start();
    }

    public void spawnFrelon(){
        System.out.println("Frelon spawning");
    };


    public void updateNest(long now){
        nest.update(now);
        if(!nest.isRunning()){
            nest=new Timer(10);
            nest.start();
            spawnFrelon();
        }

    }


    public Configuration configuration() {
        return configuration;
    }

    public Gardener getGardener() {
        return this.gardener;
    }

    public World world() {
        return world;
    }

    public boolean isSwitchLevelRequested() {
        return switchLevelRequested;
    }

    public int getSwitchLevel() {
        return switchLevel;
    }

    public void requestSwitchLevel(int level) {
        this.switchLevel = level;
        switchLevelRequested = true;
    }

    public void clearSwitchLevel() {
        switchLevelRequested = false;
    }

}
