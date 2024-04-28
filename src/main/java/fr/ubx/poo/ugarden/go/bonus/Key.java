/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go.bonus;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;

//Classe Key correspondant à la clé
public class Key extends Bonus {
    public Key(Position position, Decor decor) {
        super(position, decor);
    }

    @Override
    public void takenBy(Gardener gardener) {
        //Fonction utilisée pour que le jardinier puisse récupérer la clé
        gardener.take(this, gardener);
        this.remove();
    }
}
