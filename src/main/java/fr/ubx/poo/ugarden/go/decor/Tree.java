/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go.decor;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

//CLasse Tree correspondant à un bloc arbre
public class Tree extends Decor {
    public Tree(Position position) {
        super(position);
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        //Fonction pour vérifier que l'on peut (ne peut pas) marcher sur ce décor (jardinier)
        return gardener.canWalkOn(this);
    }

    @Override
    public boolean flyableby(Hornet hornet) {
        //Fonction pour vérifier que l'on peut (ne peut pas) voler sur ce décor (frelon)
        return hornet.canFlyOn(this);
    }
}
