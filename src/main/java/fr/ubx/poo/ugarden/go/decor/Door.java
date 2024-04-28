package fr.ubx.poo.ugarden.go.decor;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.personage.Gardener;

//Classe Door Correspondant à une porte fermée
public class Door extends Decor{

    public Door(Position position) {
        super(position);
    }

    @Override
    //Fonction pour vérifier que l'on (ne peut pas) peut marcher sur ce décor (jardinier)
    public boolean walkableBy(Gardener gardener) {
        return gardener.canWalkOn(this);
    }

}
