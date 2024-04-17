package fr.ubx.poo.ugarden.go.bonus;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.GameObject;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;

public class Open_Door extends Bonus {
    public Open_Door(Position position, Decor decor) {
        super(position, decor);
    }

    @Override
    public void takenBy(Gardener gardener) {
        gardener.take(this);
        this.remove();
    }
}
