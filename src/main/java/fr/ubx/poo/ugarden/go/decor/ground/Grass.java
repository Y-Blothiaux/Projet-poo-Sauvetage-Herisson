/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go.decor.ground;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.bonus.Bonus;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

//Classe Grass correspondant à un carré d'herbe
public class Grass extends Ground {
    
    public Grass(Position position) {
        super(position);
    }

    @Override
    public boolean IamGrass(){ 
        //Fonction indiquant si le décor est "Grass" donc un bloc d'herbe, Override pour true
        return true; 
    }

    @Override
    public void takenBy(Gardener gardener) {
        //Permet de récupérer, s'il existe, le bonus de la case, par le jardinier
        Bonus bonus = getBonus();
        if (bonus != null) {
            bonus.takenBy(gardener);
        }
    }
    public void takenBy(Hornet hornet) {
        //Permet de récupérer, s'il existe, le bonus de la case, par un frelon
        Bonus bonus = getBonus();
        if (bonus != null) {
            bonus.takenBy(hornet);
        }
    }

    @Override
    public int energyConsumptionWalk() {
        //Fonction définissant le multiplicateur de dépense énergétique ici 1
        return 1;
    }

}
