package fr.ubx.poo.ugarden.go.decor;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

//Classe Flowers correspondant à un carré de fleurs
public class Flowers extends Decor {
    
    public Flowers(Position position) {
        super(position);
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        //Fonction pour vérifier que l'on (ne peut pas) peut marcher sur ce décor (jardinier)
        return gardener.canWalkOn(this);
    }

    @Override
    public boolean flyableby(Hornet hornet) {
        //Fonction pour vérifier que l'on peut voler sur ce décor (frelon)
        return hornet.canFlyOn(this);
    }
}
