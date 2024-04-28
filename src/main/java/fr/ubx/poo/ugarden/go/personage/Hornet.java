package fr.ubx.poo.ugarden.go.personage;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.game.Direction;
import fr.ubx.poo.ugarden.game.Game;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.FlyVisitor;
import fr.ubx.poo.ugarden.go.GameObject;
import fr.ubx.poo.ugarden.go.Movable;
import fr.ubx.poo.ugarden.go.TakeVisitor;
import fr.ubx.poo.ugarden.go.decor.Decor;

//Classe Hornet correpsondant à un frelon
public class Hornet extends GameObject implements  FlyVisitor, TakeVisitor, Movable {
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
        //Fonction utilisée pour que le jardinier puisse rencontrer un frelon
        gardener.take(this, gardener);
        this.remove();
    }

    @Override
    public final boolean canMove(Direction direction) {
        //Fonction booléenne renvoyant si le frelon peut voler sur la case dans la direction donnée
        Position pos = direction.nextPosition(this.getPosition());
        if(game.world().getGrid().get(pos)!=(null)) {
            return game.world().getGrid().get(pos).flyableby(this);
        }
        return false;
    }

    @Override
    public void doMove(Direction direction) {
        //Fonction éxécutant l'action de se déplacer avec les modifications nécessaires
        Position nextPos = direction.nextPosition(getPosition());
        Decor next = game.world().getGrid().get(nextPos);
        setPosition(nextPos);
        if (next != null){
            next.takenBy(this);}
    }

    public void RandomDirection(){
        //Fonction générant une direction valable
        this.direction= Direction.random();
        if (!canMove(direction)) {
            RandomDirection();
        }
    }

    public void update(long now){
        //Fonction mettant à jour le frelon et son déplacement
        if (this.moveRequested) {
            RandomDirection();
            doMove(direction);
            this.moveRequested=false;
        }
        if(moov.isntRunning()){
            this.moov=new Timer(1);
            moov.start();
            this.moveRequested=true;
        }
        moov.update(now);
    }

    public Direction getDirection() {
        //Fonction renvoyant la direction du frelon
        return this.direction;
    }
}
