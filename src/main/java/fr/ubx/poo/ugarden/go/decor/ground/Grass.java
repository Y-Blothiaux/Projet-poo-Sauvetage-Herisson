/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go.decor.ground;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.bonus.Bonus;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

public class Grass extends Ground {
    public Grass(Position position) {
        super(position);
    }

    @Override
    public boolean IamGrass(){ return true; }
    @Override
    public void takenBy(Gardener gardener) {
        Bonus bonus = getBonus();
        if (bonus != null) {
            bonus.takenBy(gardener);
        }
    }
    public void takenBy(Hornet hornet) {
        Bonus bonus = getBonus();
        if (bonus != null) {
            bonus.takenBy(hornet);
        }
    }

    @Override
    public int energyConsumptionWalk() {
        return 1;
    }

}
