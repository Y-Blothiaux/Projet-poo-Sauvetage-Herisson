package fr.ubx.poo.ugarden.go.decor.ground;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.bonus.Bonus;
import fr.ubx.poo.ugarden.go.personage.Gardener;

//Classe Carrots correspondant à un carré de carrottes
public class Carrots extends Ground {
    
    public Carrots(Position position) {
        super(position);
    }

    @Override
    public void takenBy(Gardener gardener) {
        //Permet de récupérer, s'il existe, le bonus de la case
        Bonus bonus = getBonus();
        if (bonus != null) {
            bonus.takenBy(gardener);
        }
    }

    @Override
    public int energyConsumptionWalk() {
        //Fonction définissant le multiplicateur de dépense énergétique ici 3
        return 3;
    }
}
