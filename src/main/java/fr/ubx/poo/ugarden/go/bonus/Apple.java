package fr.ubx.poo.ugarden.go.bonus;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;

// Classe Apple correspondant aux bonus pommes
public class Apple extends Bonus {
    public Apple(Position position, Decor decor) {
        super(position, decor);
    }

    @Override
    public void takenBy(Gardener gardener) {
        //Fonction utilisée pour que le jardinier puisse récupérer la pomme puis supprimée
        gardener.take(this, gardener);
        this.remove();
    }
}
