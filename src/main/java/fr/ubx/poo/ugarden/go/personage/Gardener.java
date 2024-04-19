/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go.personage;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.game.Direction;
import fr.ubx.poo.ugarden.game.Game;
import fr.ubx.poo.ugarden.game.Level;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.GameObject;
import fr.ubx.poo.ugarden.go.Movable;
import fr.ubx.poo.ugarden.go.TakeVisitor;
import fr.ubx.poo.ugarden.go.WalkVisitor;
import fr.ubx.poo.ugarden.go.bonus.*;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.decor.OpenDoor;
import fr.ubx.poo.ugarden.go.decor.ground.Grass;
import fr.ubx.poo.ugarden.launcher.MapEntity;
import fr.ubx.poo.ugarden.launcher.MapLevel;

public class Gardener extends GameObject implements Movable, TakeVisitor, WalkVisitor {

    private int energy;
    private Direction direction;
    private boolean moveRequested = false;
    private int diseaseLevel; //rajouté
    private int insecticideNumb; //rajouté
    private boolean IsKey; // rajouté
    private Timer gardenerTimer; //rajouté
    private boolean IsWon=false;

    private Timer regen; //rajouté

    public Gardener(Game game, Position position) {

        super(game, position);
        this.direction = Direction.DOWN;
        this.energy = game.configuration().gardenerEnergy();
        this.diseaseLevel=1;
        this.insecticideNumb=0;
    }

    @Override
    public void take(Key key) {
        this.IsKey = true;
        System.out.println("I am taking the key, I should do something ...");

    }

    public void take(PoisonedApple poisonedApple) {
        this.diseaseLevel++;
        this.gardenerTimer = new Timer(10);
        this.gardenerTimer.start();
        System.out.println("I am taking the Bad apple , I should do something ...");

    }
    public void take(Apple apple) {
        this.diseaseLevel=1;
        if (this.energy <= game.configuration().energyBoost()) {
            this.energy += game.configuration().energyBoost(); //energy boost = 50
        } else { this.energy = 100; }
        this.gardenerTimer = null;
        System.out.println("I am taking the GOOD apple, I should do something ...");

    }

    public void take(Hornet_Nest hornetNest) {
// TODO
        System.out.println("I am taking the Hornet nest LOL ;D , I should do something ...");

    }



    public void take(Hedgehog hedgehog) {
        this.IsWon=true;
        System.out.println("I am taking the thing , I won, ggez, nice tuto, nice bots");

    }
    public void take(Insecticide insecticide) {
        this.insecticideNumb++;
        System.out.println("I am taking the thing , I won, ggez, nice tuto, nice bots");

    }

    public void take(Hornet hornet) {
        this.energy-=20;
        System.out.println("I am taking the Hornet");
    }
    public int getEnergy() {
        return this.energy;
    }


    public void requestMove(Direction direction) {
        if (direction != this.direction) {
            this.direction = direction;
            setModified(true);
        }
        moveRequested = true;
    }

    @Override
    public final boolean canMove(Direction direction) {
        Position pos = direction.nextPosition(this.getPosition());
        if(game.world().getGrid().get(pos)!=(null)) {
            System.out.println(new OpenDoor(pos));
            return game.world().getGrid().get(pos).walkableBy(this);
        }
        return false;
    }

    @Override
    public void doMove(Direction direction) {
        this.regen = new Timer(1);
        this.regen.start();
        Position nextPos = direction.nextPosition(getPosition());
        Decor next = game.world().getGrid().get(nextPos);
        this.energy-= this.diseaseLevel*game.world().getGrid().get(direction.nextPosition(this.getPosition())).energyConsumptionWalk();
        setPosition(nextPos);
        if (next != null)
            next.takenBy(this);
    }

    public boolean isWon() {
        return IsWon;
    }

    public void update(long now) {
        if (moveRequested) {
            if (canMove(direction)) {
                doMove(direction);
            }
        }
        if(gardenerTimer != null){
            gardenerTimer.update(now);
            if(!gardenerTimer.isRunning()){
                gardenerTimer=null;
                diseaseLevel=1;
            }
        }
        if(regen != null){
            regen.update(now);
            if(!regen.isRunning()){
                regen.start();
                if(this.energy<100) {
                    this.energy++;
                }
            }
        }

        moveRequested = false;
    }

    public void hurt(int damage) {
        energy-=damage;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getDiseaseLevel() {
        return diseaseLevel;
    }

    public int getInsecticideNumb() {
        return insecticideNumb;
    }

    public boolean getIsKey() {
        return IsKey;
    }

    public void loseInsecticide() {
        insecticideNumb--;
    }

}
