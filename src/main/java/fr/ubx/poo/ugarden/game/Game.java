package fr.ubx.poo.ugarden.game;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.go.bonus.Insecticide;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;
import javafx.geometry.Pos;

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
    private final List<Hornet> Hornets = new LinkedList<>();
    private final List<Insecticide> Insecticides = new LinkedList<>();
    private boolean newhornet;
    private List<Position> NestPos = new LinkedList<>();
    private Game[] gameTab;

    public Game(World world, Configuration configuration, Position gardenerPosition) {
        this.configuration = configuration;
        this.world = world;
        gardener = new Gardener(this, gardenerPosition);
        this.nest=new Timer(0); // Nous avons decidé que le premier frelon spawn en même de que le joueur, pour éviter 10 de jeu sans frelon.
        this.nest.start();
    }

    public void spawnHornet(){
        // La fonction spawnHornet permet de faire apparaitre des frelon sur la position du/des nid(s)
        for (int i=0; i<NestPos.size(); i++){
            Hornets.add(new Hornet(this, NestPos.get(i)));
            spawnInsecticide();
        }
        newhornet=true;



    }

    private void spawnInsecticide() {
        // La fonction spawnInsecticide permet de faire apparaitre des bouteilles d'insectiside sur une position aléatoire
        Position pos = RandPos();
        Insecticide insecticide=new Insecticide(pos,this.world.getGrid().get(pos));
        this.world.getGrid().get(pos).setBonus(insecticide);
        Insecticides.add(insecticide);
    }

    private Position RandPos(){
        // La fonction RandPos permet de renvoyer une position aléatoire que l'on utilise dans spawnInsecticide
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
        // Cette fonction permet de renvoyer la listes de tout les insecticide sur le terrain
        return Insecticides;
    }

    public boolean isNewhornet() {
        // Cette fonction permet de faire comprendre a la game qu'un nouveau frelon est arrivé
        return newhornet;
    }

    public void setNewhornet(boolean newhornet) {
        // Cette fonction permet de modifier la valeur de newhornet
        this.newhornet = newhornet;
    }

    public void setNestPos(Position nestPos) {
        // Cette fonction permet d'ajouter la valeur de la position du nid au tableau NestPos
        this.NestPos.add(nestPos);
    }

    public List<Hornet> getHornets() {
        // Cette fonction permet de recuperer le tableau contenant tout les frelons
        return Hornets;
    }

    public void updateNest(long now){
        // Cette fonction permet de verifier si le temps de faire apparaitre un frelon est arrivé
        nest.update(now);
        if(nest.isntRunning()){
            nest=new Timer(10);
            nest.start();
            spawnHornet();
        }

    }

    public Position getDoor_pos() {
        // Cette fonction permet de récupérer la position de la porte
        return door_pos;
    }

    public void setDoor_pos(Position door_pos) {
        // Cette fonction permet de définir la position de la porte

        this.door_pos = door_pos;
    }

    public Configuration configuration() {
        // Cette fonction permet de récupérer la configuration de la game
        return configuration;
    }

    public Gardener getGardener() {
        // Cette fonction permet de récupérer la position du jardinier
        return this.gardener;
    }

    public World world() {
        // Cette fonction permet de récupérer le world de la game
        return world;
    }

    public boolean isSwitchLevelRequested() {
        // Cette fonction permet de vérifier si switchLevelRequested est true
        return switchLevelRequested;
    }

    public void requestSwitchLevel(int level) {
        // Cette fonction permet de définir switchLevelRequested comme true
        this.switchLevel = level;
        switchLevelRequested = true;
    }

    public void setGameTab(Game[] gameTab) {
        // Cette fonction permet de définir le gameTab
        this.gameTab = gameTab;
    }

    public Game[] getGameTab() {
        // Cette fonction permet de récuperer le gameTab
        return gameTab;
    }

    public void clearSwitchLevel() {
        // Cette fonction permet de définir switchLevelRequested comme false
        switchLevelRequested = false;
    }

    public boolean comparePos() {
        // Cette fonction permet de vérifier si le jardinier est sur la porte
        return this.world.getGrid().get(gardener.getPosition()).OnDoor();
    }

    public List<Position> getNestPos() {
        // Cette fonction permet de récupérer le tableau de position des nids
        return NestPos;
    }
}
