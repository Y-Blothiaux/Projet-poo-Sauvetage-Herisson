package fr.ubx.poo.ugarden.game;

import fr.ubx.poo.ugarden.engine.GameEngine;
import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.go.bonus.Insecticide;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.decor.Tree;
import fr.ubx.poo.ugarden.go.decor.ground.Grass;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

import java.util.Random;
import java.util.LinkedList;
import java.util.List;

public class Game {

    private final Configuration configuration;
    private final World world;
    private Position door_pos;
    private final Gardener gardener;
    private boolean switchLevelRequested = false;
    private int switchLevel;
    private Timer nest;
    private List<Hornet> Hornets = new LinkedList<>();
    private List<Insecticide> Insecticides = new LinkedList<>();
    private boolean newhornet;
    private Position NestPos;
    private Game[] gameTab;

    public Game(World world, Configuration configuration, Position gardenerPosition) {
        this.configuration = configuration;
        this.world = world;
        gardener = new Gardener(this, gardenerPosition);
        this.nest=new Timer(10);
        this.nest.start();
    }

    public void spawnFrelon(){
        System.out.println("Frelon spawning");
        Hornets.add(new Hornet(this,NestPos));
        newhornet=true;

        spawnInsecticide();
    }

    private void spawnInsecticide() {
        Position pos = RandPos();
        Insecticide insecticide=new Insecticide(pos,this.world.getGrid().get(pos));
        this.world.getGrid().get(pos).setBonus(insecticide);
        Insecticides.add(insecticide);
    }

    private Position RandPos(){
        Random rand = new Random();
        int x = rand.nextInt(this.world.getWidth());
        int y = rand.nextInt(this.world.getHeight());
        Position pos = new Position(this.world.currentLevel(),x,y);
        if(this.world.getGrid().get(pos).IamGrass()&&this.world.getGrid().get(pos).getBonus()==null) {
            return pos;
        }
        else {
            return RandPos();
        }
    }

    public List<Insecticide> getInsecticides() {
        return Insecticides;
    }

    public boolean isNewhornet() {
        return newhornet;
    }

    public void setNewhornet(boolean newhornet) {
        this.newhornet = newhornet;
    }

    public void setNestPos(Position nestPos) {
        NestPos = nestPos;
    }

    public List<Hornet> getHornets() {
        return Hornets;
    }

    public void updateNest(long now){
        nest.update(now);
        if(!nest.isRunning()){
            nest=new Timer(10);
            nest.start();
            spawnFrelon();
        }

    }

    public Position getDoor_pos() {
        return door_pos;
    }

    public void setDoor_pos(Position door_pos) {
        this.door_pos = door_pos;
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

    public void setGameTab(Game[] gameTab) {
        this.gameTab = gameTab;
    }

    public Game[] getGameTab() {
        return gameTab;
    }

    public void clearSwitchLevel() {
        switchLevelRequested = false;
    }

    public boolean comparePos() {return this.world.getGrid().get(gardener.getPosition()).OnDoor();}

}
