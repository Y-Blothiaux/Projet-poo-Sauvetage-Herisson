package fr.ubx.poo.ugarden.go.decor;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.personage.Gardener;

//Classe OpenDoor correspondant à une porte ouverte
public class OpenDoor extends Decor{
    public OpenDoor(Position position) {
        super(position);
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        //Fonction pour vérifier que l'on peut marcher sur ce décor (jardinier)
        return gardener.canWalkOn(this);
    }

    @Override
    public boolean OnDoor(){
        //Fonction indiquant si ce décor est une porte
        return true;
    }

}
