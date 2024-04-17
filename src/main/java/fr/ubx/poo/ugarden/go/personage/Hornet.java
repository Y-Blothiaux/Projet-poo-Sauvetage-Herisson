package fr.ubx.poo.ugarden.go.personage;

import fr.ubx.poo.ugarden.game.Direction;
import fr.ubx.poo.ugarden.game.Game;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.GameObject;
import fr.ubx.poo.ugarden.go.personage.Gardener;

public class Hornet extends GameObject {
    private Direction direction;

    public Hornet(Game game, Position position) {
        super(game, position);
        this.direction = Direction.DOWN;
    }
    public void takenBy(Gardener gardener) {
        gardener.take(this);
        this.remove();
    }

    public Direction getDirection() {
        return direction;
    }
}
