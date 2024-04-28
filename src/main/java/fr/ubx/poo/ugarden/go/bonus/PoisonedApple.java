package fr.ubx.poo.ugarden.go.bonus;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;

//Classe PoisonedApple correspondant aux pommes pourries
public class PoisonedApple extends Bonus {
    public PoisonedApple(Position position, Decor decor) {
        super(position, decor);
    }

    @Override
    public void takenBy(Gardener gardener) {
        //Fonction utilisée pour que le jardinier puisse récupérer la pomme pourrie
        gardener.take(this, gardener);
        this.remove();
    }
}
