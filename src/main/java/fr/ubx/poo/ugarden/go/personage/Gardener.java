/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go.personage;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.game.Direction;
import fr.ubx.poo.ugarden.game.Game;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.GameObject;
import fr.ubx.poo.ugarden.go.Movable;
import fr.ubx.poo.ugarden.go.TakeVisitor;
import fr.ubx.poo.ugarden.go.WalkVisitor;
import fr.ubx.poo.ugarden.go.decor.Decor;

//Classe Gardener correspondant au jardinier
public class Gardener extends GameObject implements Movable, TakeVisitor, WalkVisitor {

    private int energy;
    private Direction direction;
    private boolean moveRequested = false;
    private int diseaseLevel;
    private int insecticideNumb;
    private boolean IsKey;
    private Timer gardenerTimer;
    private boolean IsWon=false;
    private Timer regen;

    public Gardener(Game game, Position position) {
        super(game, position);
        this.direction = Direction.DOWN;
        this.energy = game.configuration().gardenerEnergy();
        this.diseaseLevel=1;
        this.insecticideNumb=0;
    }

    public void requestMove(Direction direction) {
        //Fonction pour se déplacer
        if (direction != this.direction) {
            this.direction = direction;
            setModified(true);
        }
        moveRequested = true;
    }

    @Override
    public final boolean canMove(Direction direction) {
        //Fonction booléenne renvoyant si le jardinier peut marcher sur la case dans la direction donnée
        Position pos = direction.nextPosition(this.getPosition());
        if(game.world().getGrid().get(pos)!=(null)) {
            return game.world().getGrid().get(pos).walkableBy(this);
        }
        return false;
    }

    @Override
    public void doMove(Direction direction) {
        //Fonction éxécutant l'action de se déplacer avec les modifications nécessaires
        this.regen = new Timer(game.configuration().energyRecoverDuration());
        this.regen.start();
        Position nextPos = direction.nextPosition(getPosition());
        Decor next = game.world().getGrid().get(nextPos);
        this.energy-= this.diseaseLevel*game.world().getGrid().get(direction.nextPosition(this.getPosition())).energyConsumptionWalk();
        setPosition(nextPos);
        if (next != null)
            next.takenBy(this);
    }

    public boolean isWon() {
        //Fonction indiquant si la partie est gagnée, getter
        return IsWon;
    }

    public void update(long now) {
        //Fonction mettant à jour les timers nécessaires à la régénération passive
        if (moveRequested) {
            if (canMove(direction)) {
                doMove(direction);
            }
        }
        if(gardenerTimer != null){
            gardenerTimer.update(now);
            if(gardenerTimer.isntRunning()){
                gardenerTimer=null;
                diseaseLevel=1;
            }
        }
        if(regen != null){
            regen.update(now);
            if(regen.isntRunning()){
                regen.start();
                if(this.energy<game.configuration().gardenerEnergy()) {
                    this.energy++;
                }
            }
        }

        moveRequested = false;
    }

    public void hurt(int damage) {
        //Fonction infligeant des dégats d'énergie au jardinier
        this.energy-=damage;
    }

    public Direction getDirection() {
        //Fonction renvoyant la direction
        return direction;
    }

    public int getDiseaseLevel() {
        //Fonction renvoyant le niveau de maladie
        return diseaseLevel;
    }

    public int getInsecticideNumb() {
        //Fonction renvoyant le nombre de bombe insetcicides possédées par le jardinier
        return insecticideNumb;
    }

    public boolean getIsKey() {
        //Fonction renvoyant le jardinier possède la clé
        return IsKey;
    }

    public void setEnergy(int energy) {
        //Fonction définissant l'énergie du jardinier
        this.energy = energy;
    }

    public void setDiseaseLevel(int diseaseLevel) {
        //Fonction définissant le niveau de maladie du jardinier
        this.diseaseLevel = diseaseLevel;
    }

    public void setInsecticideNumb(int insecticideNumb) {
        //Fonction définissant le nombre de bombes insecticides possédées par le jardinier
        this.insecticideNumb = insecticideNumb;
    }

    public void setKey(boolean key) {
        //Fonction définissant si le jardinier possède la clé
        this.IsKey = key;
    }

    public void setGardenerTimer() {
        //Fonction initialisant le timer de maladie du jardinier 
        this.gardenerTimer = new Timer(game.configuration().diseaseDuration());
    }

    public void setGardenerTimer(Timer gardenerTimer) {
        //Fonction définissant le timer de maladie du jardinier
        this.gardenerTimer = gardenerTimer;
    }

    public void setWon(boolean won) {
        //Fonction définissant si la partie est gagnée
        this.IsWon = won;
    }

    public Timer getGardenerTimer() {
        //Fonction récupérant le timer de maladie
        return this.gardenerTimer;
    }

    public int getEnergy() {
        //Fonction récupérant le niveau d'énergie
        return this.energy;
    }

    public void loseInsecticide() {
        //Fonction décrémentant de 1 le bombre d'insecticide
        this.insecticideNumb--;
    }

    public Game getGame(){
        //Fonction renvoyer la game
        return this.game;
    }

}
