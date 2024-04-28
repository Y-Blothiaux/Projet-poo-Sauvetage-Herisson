/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go.decor.ground;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.decor.Decor;

//Classe Ground, sous-classe de Décor, appliquée à tout les types de sols
public abstract class Ground extends Decor {

    public Ground(Position position) {
        super(position);
    }

}
