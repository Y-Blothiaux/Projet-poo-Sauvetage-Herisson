package fr.ubx.poo.ugarden.go.personage;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.game.Direction;
import fr.ubx.poo.ugarden.game.Game;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.FlyVisitor;
import fr.ubx.poo.ugarden.go.Flyable;
import fr.ubx.poo.ugarden.go.GameObject;
import fr.ubx.poo.ugarden.go.Movable;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;

public class Hornet extends GameObject implements FlyVisitor, Movable {
    private Direction direction;
    private Timer moov;
    private boolean moveRequested = false;

    public Hornet(Game game, Position position) {
        super(game, position);
        this.direction = Direction.DOWN;
        this.moov = new Timer(1);
        moov.start();
    }
    public void takenBy(Gardener gardener) {
        gardener.take(this);
        this.remove();
    }

    @Override
    public final boolean canMove(Direction direction) {
        Position pos = direction.nextPosition(this.getPosition());
        if(game.world().getGrid().get(pos)!=(null)) {
            return game.world().getGrid().get(pos).flyableby(this);
        }
        return false;
    }

    @Override
    public void doMove(Direction direction) {
        Position nextPos = direction.nextPosition(getPosition());
        setPosition(nextPos);
    }

    public void RandomDirection(){
        this.direction=direction.random();
        System.out.println(direction);
        if (!canMove(direction)) {
            RandomDirection();
        }
    }

    public void update(long now){
        if (moveRequested) {
            RandomDirection();
            doMove(direction);
            moveRequested=false;
        }
        if(!moov.isRunning()){
            moov=new Timer(1);
            moov.start();
            moveRequested=true;
        }
        moov.update(now);
    }

    public Direction getDirection() {
        return direction;
    }
}
